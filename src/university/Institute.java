import java.util.ArrayList;
import java.util.List;

public class Institute {
    public String name;
    public String address;
    public List<ResearchAssociate> associates = new ArrayList<ResearchAssociate>();

    public Institute(String name, String address) {
        this.name = name;
        this.address = address;
    }
}