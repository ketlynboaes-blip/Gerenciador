import java.sql.Date;
public class Fornecedor {
    private int id;
    private String razaoSocial;
    private String cnpj;
    private String telefone;
    private String cidade;
    private int prazoEntregaDias;
    private double valorMedioCompra;
    private Date dataCadastro;
    public Fornecedor(int id, String razaoSocial, String cnpj, String telefone, String cidade, int prazoEntregaDias, double valorMedioCompra, Date dataCadastro) {
        this.id = id;
        this.razaoSocial = razaoSocial;
        this.cnpj = cnpj;
        this.telefone = telefone;
        this.cidade = cidade;
        this.prazoEntregaDias = prazoEntregaDias;
        this.valorMedioCompra = valorMedioCompra;
        this.dataCadastro = dataCadastro;
    }
    public int getId() { return id; }
    public String getRazaoSocial() { return razaoSocial; }
    public String getCnpj() { return cnpj; }
    public String getTelefone() { return telefone; }
    public String getCidade() { return cidade; }
    public int getPrazoEntregaDias() { return prazoEntregaDias; }
    public double getValorMedioCompra() { return valorMedioCompra; }
    public Date getDataCadastro() { return dataCadastro; }
}
