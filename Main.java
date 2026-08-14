import static java.lang.IO.*;
void main() {
     int opcao = 0;

     contaBancaria banco = new contaBancaria();

     banco.setTitular(readln("Qual nome do titular? "));
     banco.setLimite(Float.parseFloat(readln("Informe o limete da conta: ")));

     IO.println("Nome do titular da conta: "  + banco.getTitular());

     while (opcao != 4){


          println("==== Sr/a " + banco.getTitular() + " o que você gostaria de fazer? ==== ");
          println("1 - Consultar o saldo");
          println("2 - Depositar");
          println("3 - Sacar");
          println("4 - Sair");

          opcao = Integer.parseInt(readln("Escolha uma opção: "));

          if (opcao == 1){
               println(banco.getSaldo());
               println(banco.getLimite());
          }

          if (opcao == 2){
               banco.depositar(Double.parseDouble(readln("Quanto você deseja depositar: ")));
               println("Saldo atual: " + banco.getSaldo());
          }

          if (opcao == 3){
               banco.setSacar(Float.parseFloat(readln("Quanto você deseja sacar: ")));
               println("Saldo atual: " + banco.getSaldo());
          }

          if (opcao == 4){
               println("Saido da conta ...");
               break;
          }
     }

}
