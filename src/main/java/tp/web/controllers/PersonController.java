package tp.web.controllers;

import tp.web.models.Person;
import tp.web.models.requests.PersonForm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@Controller
public class PersonController {

    private static List<Person> persons = new ArrayList<>();
    private static Long idCount = 0L;

    static {
        persons.add(new Person(++idCount, "AyMA", "AssAou"));
        persons.add(new Person(++idCount, "HiSa", "BaiLaa"));
    }

    @Value("${welcome.message}")
    private String message;

    @Value("${error.message}")
    private String errorMessage;


    @RequestMapping(value = {"/", "/index"})
    public String index(Model model) {
        model.addAttribute("message", message);
        return "index";
    }

    // GET /personList -> liste des personnes
    @GetMapping("/personList")
    public String personList(Model model) {
        model.addAttribute("persons", persons);
        return "personList";
    }

    // GET /addPerson -> afficher le formulaire
    @GetMapping("/addPerson")
    public String showAddPersonPage(Model model) {
        PersonForm personForm = new PersonForm();
        model.addAttribute("personForm", personForm);
        return "addPerson";
    }

    // POST /addPerson -> traiter le formulaire
    @PostMapping("/addPerson")
    public String savePerson(Model model,
                             @ModelAttribute("personForm") PersonForm personForm) {

        String firstName = personForm.getFirstName();
        String lastName = personForm.getLastName();

        if (firstName != null && firstName.length() > 0 &&
                lastName != null && lastName.length() > 0) {

            Person newPerson = new Person(++idCount, firstName, lastName);
            persons.add(newPerson);

            return "redirect:/personList";
        }

        model.addAttribute("errorMessage", errorMessage);
        return "addPerson";
    }
}