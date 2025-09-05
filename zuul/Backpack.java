import java.util.ArrayList;

public class Backpack {

    private double backpackCapacity; //This is how much the backpack can carry in pounds
    private ArrayList<Item> backpackContent;
    private double backpackWeight;
    private int itemsInBag;

    public Backpack () {

        backpackContent = new ArrayList<Item>();
        backpackCapacity = 100.0;
        backpackWeight = 0.0;
        itemsInBag = 0;
    }

    public void add(Item item){

        if (backpackCapacity - backpackWeight > item.getWeight()) {
            if (backpackContent.add(item)){
                backpackWeight += item.getWeight();
                itemsInBag += 1;
                System.out.println("You just added " + item.getName() + " to your backpack");
            } else {
                System.out.println("The Item was not added");
            }
        } else {
            System.out.println("You have not enough space for this item");
        }

    }


    public Item empty() {

        return backpackContent.removeFirst();
    }

    public Item pick(String item) {
        for (Item pickItem: backpackContent) {
            if ((pickItem.getName()).equals(item)){
                backpackContent.remove(pickItem);
                backpackWeight -= pickItem.getWeight();
                itemsInBag -= 1;

                return pickItem;
            }
        }
        System.out.println("Item not found in backpack");
        return null;

    }

    public void IncreaseCapacity(Double capacity){

        backpackCapacity += capacity;
        System.out.println("Your backpack's capacity has increased");
    }

    public int getNumItem () {
        return itemsInBag;
    }

    public void showBag() {
        System.out.println("Your current bag weight " + backpackWeight + " and it contains:\n");
        for (Item pickItem: backpackContent) {
           System.out.println(pickItem.getDescription());
        }

    }
}
