public class DVD extends itemBiblioteca{
    private String autor;

    public DVD(String id, String titulo, boolean estadoPrestado, String autor) {
        super(id, titulo, estadoPrestado);
        this.autor = autor;
    }

    @Override
    public int getDiasMaximosPrestamo() {
        return 3;
    }

    @Override
    public double calcularMulta(int diasRetraso) {
        return diasRetraso * 2;
    }
}
