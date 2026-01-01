public static void inputBuku(){
    System.out.println("\t\t\t-- INPUT BUKU --");
    int jml,no=1;
    System.out.print("Masukan jumlah buku : ");
    jml = input.nextInt();        
    for(int i = banyak;i < banyak+jml;i++)
    {
    System.out.println("Buku ke "+no);
    System.out.print("Kode Buku : ");buku1[i][0] = input.nextInt();
    input.nextLine();
    System.out.print("Judul Buku : ");buku2[i][0] = input.nextLine();
    System.out.print("Pengarang : ");buku2[i][1] = input.nextLine();
    System.out.print("Tahun Terbit : ");buku1[i][1] = input.nextInt(); 
    no++;
    }
    banyak+=jml;
    System.out.print("Buku berhasil disimpan !");
    }

    public static void daftarBuku(){
        System.out.println("Kode                   Judul                          Pengarang          Tahun");
        System.out.println("001     Dasar-Dasar Teknik Informatika         Novega Pratama Adiputra    2020");
        System.out.println("002     Pengantar Teknologi Informasi          Buhori Muslim              2017");
        System.out.println("003     Metode Penelitian Teknik Informatika   Ade Johar                  2016");
        System.out.println("=============================================");
        int tkode,ttahun;
        String tjudul,tpengarang;
        for(int i = 0;i < banyak;i++)
        {
        for(int j=i+1;j < banyak;j++)
        {
        if(buku1[i][0] > buku1[j][0])
        {
        tkode = buku1[i][0];
        buku1[i][0] = buku1[j][0];
        buku1[j][0] = tkode;
        ttahun = buku1[i][1];
        buku1[i][1] = buku1[j][1];
        buku1[j][1] = ttahun;
        tjudul = buku2[i][0];
        buku2[i][0] = buku2[j][0];
        buku2[j][0] = tjudul;
        tpengarang = buku2[i][1];
        buku2[i][1] = buku2[j][1];
        buku2[j][1] = tpengarang;
        }
        }
        System.out.println(buku1[i][0]+"     "+buku2[i][0]+"     "+buku2[i][1]+"     "+buku1[i][1]);
        }
        }