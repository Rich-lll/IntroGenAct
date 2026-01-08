import java.util.Objects;

public class Box<T> {



        private T value;

        public Box() {
            this.value = null;
        }

        public Box(T value) {
            this.value = value;
        }

        public void set(T value){
            this.value = value;
        }

        public void set(Box<T> box) {
            this.value = box.value;
        }

        public T get() {
            return value;
        }

        public boolean isEmpty() {
            return value == null;
        }

}
