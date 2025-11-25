import java.util.List;

import java.util.Arrays;


public class Trie
 {
    private static final int ALPHABET_SIZE = 26;

    private static class Node 
    {
        Node[] children = new Node[ALPHABET_SIZE]; 
        boolean end;   // end - признак окончания слова                    
    }

    private final Node root = new Node(); // корневой узел

    private int charToIndex(char c) 
    {
        return c - 'a'; // преобразование чара в индекс (0-25)
    }

    public void insert(String word) 
    {
        if (word == null || word.isEmpty()) return;

        Node cur = root;

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);

            int idx = charToIndex(ch);
            if (idx < 0 || idx >= ALPHABET_SIZE) return;
            
            if (cur.children[idx] == null) {
                cur.children[idx] = new Node();
            }
            cur = cur.children[idx];
        }
        cur.end = true;
    }

    public boolean contains(String word) {
        if (word == null || word.isEmpty()) return false;
        
        Node node = findNode(word); // ищем узел соответствующий последнему символу слова
        return node != null && node.end;
    }

    public boolean startsWith(String prefix) {
        if (prefix == null || prefix.isEmpty()) return false;
    
        Node node = findNode(prefix);
        return node != null;
    }

    public List<String> getByPrefix(String prefix) 
    {
        if (prefix == null || prefix.isEmpty()) 
        {
            return Arrays.asList(new String[0]);
        }

        Node node = findNode(prefix);
        if (node == null) return Arrays.asList(new String[0]);

        WordCollector collector = new WordCollector();
        StringBuilder sb = new StringBuilder(prefix); 
        dfsCollect(node, sb, collector);

        String[] array = collector.toArray();
        return Arrays.asList(array);
    }

    private Node findNode(String s) 
    {
        Node current = root; // начало с корня

        for (int i = 0; i < s.length(); i++) // проход по символам строки
        {
            char ch = s.charAt(i);
            int idx = charToIndex(ch);

            if (idx < 0 || idx >= ALPHABET_SIZE) return null; // если неверный символ
            
            Node next = current.children[idx];
            if (next == null)  return null;
            
            current = next; // переход к следующему 
        }
        return current;
    }

   
    private void dfsCollect(Node node, StringBuilder sb, WordCollector collector) // обход в глубину для сбора слов
    {
        if (node.end) collector.add(sb.toString()); // если узел - конец слова, добавляем его

        for (int i = 0; i < ALPHABET_SIZE; i++) {
            Node child = node.children[i];

            if (child != null) 
            {
                char ch = (char)('a' + i); // получение символа из индекса
                sb.append(ch);
                dfsCollect(child, sb, collector);
                sb.deleteCharAt(sb.length() - 1); // откатываем символ
            }
        }
    }

    private static class WordCollector // вспомогательный класс для сбора слов
    {
        private String[] data = new String[16];
        private int size = 0;

        void add(String s) 
        {
            if (size == data.length) grow(); // увеличение емкости массива при необходимости
            data[size++] = s;
        }

        private void grow() // увеличивает емкость массива
        {
            int newCapacity = data.length * 2;
            String[] newData = new String[newCapacity];
            for (int i = 0; i < data.length; i++) newData[i] = data[i];
            
            data = newData;
        }

        String[] toArray() // преобразование собранных слов в массив
        {
            String[] res = new String[size];
            for (int i = 0 ; i < size ; i++) res[i] = data[i];
            return res;
        }
    }

}