
class TrieNode {
    TrieNode[] links = new TrieNode[26];
    boolean flag = false;
}
class WordDictionary {


    TrieNode root;
    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode node = root;
        for(char c : word.toCharArray()){
            if(node.links[c-'a'] == null){
                node.links[c-'a'] = new TrieNode();
            
            }
            node = node.links[c-'a'];

        }
        node.flag = true;
    }
    
    public boolean search(String word) {
        return dfs(0, root ,word);
    }

    public boolean dfs(int j, TrieNode root, String word){
        TrieNode node = root;
        for(int i = j; i < word.length(); i++){
            
            char c = word.charAt(i);
            if(word.charAt(i) == '.'){
                if(node == null) return false;
                for(TrieNode child : node.links){
                    if(child != null && dfs(i+1, child, word)){
                        return true;
                    }
                }
                return false;
            }
            else{
                
               
                node = node.links[c-'a'];
                 if(node == null){
                    return false;
                }
            }
            

        }
        return node.flag;
    }
}
