public class prisontes {
    public static void main(String[] args) {
        prison bubba = new prison();
        bubba.name = "bubba";
        bubba.height = 6.10;
        bubba.sentence = 3;

        prison twitch = new prison();
        twitch.name = "twitch";
        twitch.height = 7.10;
        twitch.sentence = 5;

        System.out.println(bubba); // prisontest.prison@251a69d7
        System.out.println(twitch); // prisontest.prison@7344699f

        System.out.println("apakah bubba == twitch? " + (bubba == twitch));

        prison copy = new prison();
        copy.name = "bubba";
        copy.height = 6.10;
        copy.sentence = 3;

        System.out.println("apakah bubba == copy?" + (bubba == copy));

        prison ref1 = new prison();
        ref1.name = "ref1bubba";
        prison ref2 = ref1;
        ref2.name = "ref2twitch";

        System.out.println("nama ref1 adalah " + ref1.name);

        System.out.println("apakah ref1 == ref2? " + (ref1 == ref2));

    }// end method main
}// end