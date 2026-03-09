package ordenacoes;

import utils.Arquivo;
import utils.Registro;

public class Arquivos {

    private Arquivo arquivo;

    public void HeapSort(Arquivo arquivo)
    {

    }

    public void ShellSort()
    {

        int dist = 1;
        int i, pos;
        Registro aux = null;
        while(dist < arquivo.filesize())
            dist = 3 * dist + 1;
        dist = dist/3;
        while(dist > 0)
        {
            i = dist;
            pos = i;
            while(i < arquivo.filesize())
            {
                arquivo.seekArq(i);
                aux.leDoArq(arquivo);
                while(pos > 0 && aux < vet[pos-dist])
                {
                    vet[pos] = vet[pos-dist];
                    pos = pos-dist;
                }
                vet[pos] = aux;
                i++;
            }
            dist = dist/3;
        }
    }
}
