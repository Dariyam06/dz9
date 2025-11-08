public class Main {

    static class TV {
        public void on() { System.out.println("TV включен"); }
        public void off() { System.out.println("TV выключен"); }
    }

    static class AudioSystem {
        public void on() { System.out.println("Аудиосистема включена"); }
        public void off() { System.out.println("Аудиосистема выключена"); }
        public void setVolume(int v) { System.out.println("Громкость установлена на: " + v); }
    }

    static class DVDPlayer {
        public void play() { System.out.println("DVD воспроизведение..."); }
        public void stop() { System.out.println("DVD остановлен."); }
    }

    static class GameConsole {
        public void on() { System.out.println("Игровая консоль включена"); }
        public void startGame() { System.out.println("Игра запущена!"); }
    }

    // Фасад
    static class HomeTheaterFacade {
        private TV tv;
        private AudioSystem audio;
        private DVDPlayer dvd;
        private GameConsole console;

        public HomeTheaterFacade(TV tv, AudioSystem audio, DVDPlayer dvd, GameConsole console) {
            this.tv = tv;
            this.audio = audio;
            this.dvd = dvd;
            this.console = console;
        }

        public void watchMovie() {
            System.out.println("\n=== РЕЖИМ: ФИЛЬМ ===");
            tv.on();
            audio.on();
            audio.setVolume(15);
            dvd.play();
        }

        public void playGame() {
            System.out.println("\n=== РЕЖИМ: ИГРА ===");
            console.on();
            audio.on();
            audio.setVolume(20);
            console.startGame();
        }

        public void turnOffAll() {
            System.out.println("\n=== ВЫКЛЮЧЕНИЕ ВСЕЙ СИСТЕМЫ ===");
            tv.off();
            audio.off();
            dvd.stop();
        }
    }



    // ------- КОМПОЗИТ --------
    static abstract class FileSystemComponent {
        protected String name;

        public FileSystemComponent(String name) {
            this.name = name;
        }

        public abstract void display();
        public abstract int getSize();
    }

    static class File extends FileSystemComponent {
        private int size;

        public File(String name, int size) {
            super(name);
            this.size = size;
        }

        @Override
        public void display() {
            System.out.println("Файл: " + name + " (" + size + " KB)");
        }

        @Override
        public int getSize() {
            return size;
        }
    }

    static class Directory extends FileSystemComponent {
        private java.util.ArrayList<FileSystemComponent> children = new java.util.ArrayList<>();

        public Directory(String name) {
            super(name);
        }

        public void add(FileSystemComponent c) {
            if (!children.contains(c)) children.add(c);
        }

        @Override
        public void display() {
            System.out.println("Папка: " + name);
            for (FileSystemComponent c : children) {
                c.display();
            }
        }

        @Override
        public int getSize() {
            int total = 0;
            for (FileSystemComponent c : children) total += c.getSize();
            return total;
        }
    }



    public static void main(String[] args) {

        // Фасад демонстрация
        TV tv = new TV();
        AudioSystem audio = new AudioSystem();
        DVDPlayer dvd = new DVDPlayer();
        GameConsole console = new GameConsole();

        HomeTheaterFacade homeTheater = new HomeTheaterFacade(tv, audio, dvd, console);

        homeTheater.watchMovie();
        homeTheater.playGame();
        homeTheater.turnOffAll();


        // Композит демонстрация
        System.out.println("\n\n=== ИЕРАРХИЯ ФАЙЛОВ ===");

        Directory root = new Directory("Root");
        Directory images = new Directory("Images");

        File song = new File("song.mp3", 5000);
        File photo = new File("photo.png", 1500);

        images.add(photo);
        root.add(song);
        root.add(images);

        root.display();
        System.out.println("Общий размер: " + root.getSize() + " KB");
    }
}