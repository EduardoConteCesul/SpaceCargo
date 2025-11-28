package br.cesul.spacecargo.viewmodel;

import br.cesul.spacecargo.config.MongoConfig;
import br.cesul.spacecargo.repository.CargoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CargoViewModelTest {

    private CargoRepository repo;
    private CargoListViewModel vm;

    @BeforeEach
    void setup() {
        // Setup de integração: Repo real (coleção de teste) + ViewModel
        repo = new CargoRepository(MongoConfig.database(), "cargos_vm_test");
        repo.deleteAll();
        vm = new CargoListViewModel(repo);
    }

    @Test
    @DisplayName("addNew deve BLOQUEAR dados inválidos e reportar ERRO")
    void addNew_invalidData() {
        // Cenário 1: Peso inválido
        // ACT: Tente adicionar com peso negativo
        vm.addNew("Desc", "Dest", -100);

        // ASSERT:
        // 1. A lista (vm.getItems()) deve estar vazia.
        // 2. A propriedade error (vm.errorProperty()) deve conter texto.
        assertEquals(vm.getItems().size(), 0);
        assertEquals("ERRO", vm.errorProperty().getValue());
    }

    @Test
    @DisplayName("addNew deve SALVAR dados válidos e ATUALIZAR a lista")
    void addNew_validData() {
        // Cenário: Tudo válido
        // ACT: vm.addNew Válido
        vm.addNew("Desc", "Dest", 100);


        // ASSERT:
        // 1. A lista deve ter tamanho 1.
        assertEquals(vm.getItems().size(), 1);
        assertEquals(null, vm.errorProperty().getValue());
        // 2. O erro deve estar vazio.
    }

    @Test
    @DisplayName("loadAll deve preencher a lista com dados do banco")
    void loadAll_populatesList() {
        // Insira dados no repo manualmente, chame vm.loadAll() e verifique vm.getItems()
        vm.addNew("Desc", "Dest", 100);
        vm.addNew("Desc2", "Dest2", 100);
        vm.addNew("Desc3", "Dest4", 100);

        assertEquals(vm.getItems().size(), 3);
    }

    // BÔNUS: Se quiser testar com Mockito, pode criar um novo arquivo CargoViewModelMockTest
}