public class CharacterStream {
    private String content;
    private int position;
    
    public CharacterStream() {
        this.content = "";
        this.position = 0;
    }
    
    public CharacterStream(String content) {
        this.content = content;
        this.position = 0;
    }
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
    }
    
    public int getPosition() {
        return position;
    }
    
    public void setPosition(int position) {
        this.position = position;
    }
}