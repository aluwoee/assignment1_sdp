public class User {
    private String username;
    private String email;
    private String phone;
    private int age;

    private User(Builder builder) {
        this.username = builder.username;
        this.email = builder.email;
        this.phone = builder.phone;
        this.age = builder.age;
    }
    public String toString() {
        return "User {" +
                "username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", age=" + age +
                '}';
    }
    public static class Builder {
        private String username;
        private String email;
        private String phone;
        private int age;

        public Builder(String username) {
            this.username = username;
        }
        public Builder email(String email) {
            this.email = email;
            return this;
        }
        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }
        public Builder age(int age) {
            if (age < 0) {
                throw new IllegalArgumentException("Age must be a positive integer");
            }
            this.age = age;
            return this;
        }

        public User build() {
            return new User(this);
        }
    }
}
