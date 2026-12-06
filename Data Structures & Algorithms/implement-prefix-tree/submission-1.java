class TrieNode   {
    TrieNode links[] = new TrieNode[26];
    boolean flag = false;
}
class PrefixTree{
    public TrieNode root;
    public PrefixTree  () {
         root = new TrieNode();
    }

    public void insert(String word) {
        TrieNode node = root;
        for(char c : word.toCharArray()){  
            if(node.links[c-'a'] == null)  {   
            node.links[c - 'a'] = new TrieNode();
            }
            node = node.links[c - 'a'];
        }
        node.flag = true;

    }

    public boolean search(String word) {
       TrieNode node = find(word);
       return node != null && node.flag;


    }

    public boolean startsWith(String prefix) {
        TrieNode node = find(prefix);
        return node!= null;

    }
    public TrieNode find(String word){
        TrieNode node = root;
        for(char c : word.toCharArray()){
            
            node = node.links[c - 'a'];
            if(node == null) return null;
        }
        return node;
    }
}
