public class Main {
    public static void main(String[] args) {
        User user1 = new User.Builder("aluana")
                .email("aluanamuslimova@gmail.com")
                .phone("+77086769630")
                .age(18)
                .build();

        User user2 = new User.Builder("medina")
                .email("medinaalish@gmail.com")
                .phone("+77479372443")
                .age(17)
                .build();

        System.out.println(user1);
        System.out.println(user2);
    }
}
