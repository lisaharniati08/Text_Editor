import java.util.Stack;

class TextEditor {
    private String text;
    private Stack<String> undoStack;
    private Stack<String> redoStack;

    public TextEditor() {
        text = "";
        undoStack = new Stack<>();
        redoStack = new Stack<>();
    }

    public void write(String newText) {
        // Simpan kondisi sebelum berubah
        undoStack.push(text);
        // Ada perubahan baru, redo harus dikosongkan
        redoStack.clear();
        // Tambah teks baru
        text += newText;
    }

    public void undo() {
        if (undoStack.isEmpty()) {
            System.out.println("Tidak ada yang bisa di-undo.");
            return;
        }
        // Simpan kondisi sekarang agar bisa di-redo
        redoStack.push(text);
        // Kembalikan kondisi sebelumnya
        text = undoStack.pop();
    }

    public void redo() {
        if (redoStack.isEmpty()) {
            System.out.println("Tidak ada yang bisa di-redo.");
            return;
        }
        // Simpan kondisi sekarang sebelum redo
        undoStack.push(text);
        // Kembalikan ke kondisi baru
        text = redoStack.pop();
    }

    public void show() {
        System.out.println("Isi Editor: " + text);
    }
}

public class Main {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();

        editor.write("Hello ");
        editor.write("World!");
        editor.show();

        editor.undo();
        editor.show();

        editor.redo();
        editor.show();

        editor.write(" Aku artist!");
        editor.show();
    }
}
