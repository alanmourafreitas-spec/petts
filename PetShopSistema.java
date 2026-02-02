import java.time.LocalDateTime;
import java.util.ArrayList;

/*
 * Sistema simples de Pet Shop
 * Feito para fins de estudo (nível iniciante)
 */
public class PetShopSistema {

    public static void main(String[] args) {

        // Criando o pet shop
        PetShop petShop = new PetShop();

        // Criando um cliente
        Cliente cliente = new Cliente("Ana", "12345678900");

        // Criando um cachorro
        Cachorro cachorro = new Cachorro("Rex", 5);

        // Ligando o cachorro ao cliente
        cliente.adicionarAnimal(cachorro);

        // Adicionando cliente ao pet shop
        petShop.adicionarCliente(cliente);

        // Criando um serviço de banho
        Banho banho = new Banho("grande");

        // Criando um agendamento
        Agendamento agendamento = new Agendamento(
                cliente,
                cachorro,
                banho,
                LocalDateTime.now()
        );

        // Adicionando o agendamento ao pet shop
        petShop.adicionarAgendamento(agendamento);

        // Marcando o serviço como realizado
        agendamento.marcarComoRealizado();

        // Mostrando resultados
        System.out.println(agendamento);
        System.out.println("Receita total: R$ " + petShop.calcularReceitaTotal());
    }
}

/* ================= ANIMAL ================= */
class Animal {
    String nome;
    int idade;

    public Animal(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String getTipo() {
        return "Animal";
    }

    @Override
    public String toString() {
        return getTipo() + " - " + nome + " (" + idade + " anos)";
    }
}

/* ================= CACHORRO ================= */
class Cachorro extends Animal {

    public Cachorro(String nome, int idade) {
        super(nome, idade);
    }

    @Override
    public String getTipo() {
        return "Cachorro";
    }
}

/* ================= SERVIÇO ================= */
class Banho {
    String porte;
    double preco;

    public Banho(String porte) {
        this.porte = porte;

        if (porte.equals("pequeno")) {
            preco = 40;
        } else if (porte.equals("medio")) {
            preco = 60;
        } else if (porte.equals("grande")) {
            preco = 80;
        } else {
            preco = 0;
        }
    }

    public double getPreco() {
        return preco;
    }

    public String getDescricao() {
        return "Banho (" + porte + ")";
    }
}

/* ================= CLIENTE ================= */
class Cliente {
    String nome;
    String cpf;
    ArrayList<Animal> animais = new ArrayList<>();

    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public void adicionarAnimal(Animal animal) {
        animais.add(animal);
    }

    @Override
    public String toString() {
        return nome + " - CPF: " + cpf;
    }
}

/* ================= AGENDAMENTO ================= */
class Agendamento {
    Cliente cliente;
    Animal animal;
    Banho servico;
    LocalDateTime dataHora;
    boolean realizado = false;

    public Agendamento(Cliente cliente, Animal animal, Banho servico, LocalDateTime dataHora) {
        this.cliente = cliente;
        this.animal = animal;
        this.servico = servico;
        this.dataHora = dataHora;
    }

    public void marcarComoRealizado() {
        realizado = true;
    }

    public double getValor() {
        if (realizado) {
            return servico.getPreco();
        }
        return 0;
    }

    @Override
    public String toString() {
        return cliente + " | " + animal + " | " +
               servico.getDescricao() + " | " +
               (realizado ? "REALIZADO" : "PENDENTE");
    }
}

/* ================= PETSHOP ================= */
class PetShop {
    ArrayList<Cliente> clientes = new ArrayList<>();
    ArrayList<Agendamento> agendamentos = new ArrayList<>();

    public void adicionarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public void adicionarAgendamento(Agendamento agendamento) {
        agendamentos.add(agendamento);
    }

    public double calcularReceitaTotal() {
        double total = 0;
        for (Agendamento a : agendamentos) {
            total += a.getValor();
        }
        return total;
    }
}
