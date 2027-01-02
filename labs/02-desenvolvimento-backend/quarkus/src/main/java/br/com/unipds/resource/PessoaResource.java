package br.com.unipds.resource;

import br.com.unipds.model.Pessoa;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/pessoa")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PessoaResource {

    @GET
    public List<Pessoa> getPessoa() {
        return Pessoa.listAll();
    }

    @GET
    @Path("/anoNascimento")
    public List<Pessoa> getPessoaByAnoNascimento(@QueryParam("anoNascimento") int anoNascimento) {
        return Pessoa.findByAnoNascimento(anoNascimento);
    }

    @POST
    @Transactional
    public Pessoa setPessoa(Pessoa pessoa){
        pessoa.id = null;
        pessoa.persist();

        return pessoa;

    }

    @PUT
    @Transactional
    public Pessoa updatePessoa(Pessoa pessoa){
        Pessoa p = Pessoa.findById(pessoa.id);

        if(p == null){
            throw new NotFoundException();
        }

        p.nome = pessoa.nome;
        p.anoNascimento = pessoa.anoNascimento;

        return p;
    }


    @DELETE
    @Transactional
    public void deletePessoa(int id) {
        Pessoa.deleteById(id);
    }
}
