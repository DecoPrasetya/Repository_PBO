public class eWallet {
    int saldo;

    public void topup(int nominalTopup) {
        this.saldo += nominalTopup;
    }

    public int cekSaldo() {
        return this.saldo;
    }

    public void tuku(int nominalBarang){
        this.saldo -= nominalBarang;
    }
}
