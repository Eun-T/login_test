package vo;


public class Member {
    private int no;
    private String id;
    private int password;
    private String name;
    private String email;
    private String created;

    public Member(String id, int password, int no, String name, String email, String created) {
        this.id = id;
        this.password = password;
        this.no = no;
        this.name = name;
        this.email = email;
        this.created = created;
    }

    public Member() {
    }

    public int getNo() {
        return no;
    }

    public void setNo(int no) {
        this.no = no;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getPassword() {
        return password;
    }

    public void setPassword(int password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCreated() {
        return created;
    }

    public void setCreated(String created) {
        this.created = created;
    }

}
