import java.util.List;


  public class Main {

    public static void main(String[] args) 
    {
        Trie trie = new Trie();

        trie.insert("java");
        trie.insert("apple");
        trie.insert("application");
        trie.insert("banana");

        System.out.println(trie.contains("app"));
        System.out.println(trie.startsWith("ban"));
        System.out.println(trie.startsWith("dog")); 

        List<String> words = trie.getByPrefix("app");

        System.out.println(words); 
    }
    
}
