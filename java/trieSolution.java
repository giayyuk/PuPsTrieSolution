class trieSolution {
  private Node root;

  public static void main(String argv[]) {
    trieSolution t = new trieSolution();
    t.insert("hello world");
    System.out.println(t.contains("hello world"));
  }
  public trieSolution () {
    this.root = new Node(false);
  }
  
  public void insert(String word) {
    Node current = root;
    for (char ch : word.toCharArray()) {
      current = current.children.computeIfAbsent(ch, c -> new Node(false));
    }
    current.isEndOfWord = true;
  }

  public boolean contains(String word) {
    Node current = this.root;
    for (char ch : word.toCharArray()) {
      Node node = current.children.get(ch);
    if (node == null) {
      return false;
    }
      current = node;
    }
    return current.isEndOfWord;
  }

  public boolean containsPrefix(String word) {
  Node current = this.root;
  for (char ch : word.toCharArray()) {
    Node node = current.children.get(ch);
    if (node == null) {
    return false;
    }
    current = node;
    }
    return true;
  }
}
