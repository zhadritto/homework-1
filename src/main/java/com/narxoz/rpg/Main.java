package com.narxoz.rpg;

import com.narxoz.rpg.character.Character;
import com.narxoz.rpg.character.factory.*;
import com.narxoz.rpg.equipment.*;
import com.narxoz.rpg.equipment.medieval.MedievalEquipmentFactory;
import com.narxoz.rpg.equipment.magic.MagicEquipmentFactory;
import com.narxoz.rpg.equipment.ranger.RangerEquipmentFactory;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== RPG Character & Equipment System ===\n");
        CharacterFactory characterFactory = new CharacterFactory();
        characterFactory.register("warrior", new WarriorCreator());
        characterFactory.register("mage", new MageCreator());
        characterFactory.register("archer", new ArcherCreator());

        Character warrior = characterFactory.create("warrior", "Diluc");
        Character mage = characterFactory.create("mage", "Lisa");
        Character archer = characterFactory.create("archer", "Fischl");

        EquipmentFactory medievalFactory = new MedievalEquipmentFactory();
        EquipmentFactory magicFactory = new MagicEquipmentFactory();
        EquipmentFactory rangerFactory = new RangerEquipmentFactory();
        equipAndDisplay(warrior, medievalFactory, "Medieval");
        equipAndDisplay(mage, magicFactory, "Magic");
        equipAndDisplay(archer, rangerFactory, "Ranger");

        System.out.println("\n=== Demo Complete ===");
    }


    private static void equipAndDisplay(
            Character character,
            EquipmentFactory equipmentFactory,
            String themeName
    ) {
        System.out.println("Creating " + character.getClass().getSimpleName() + "...");
        System.out.println(character.getStats());
        System.out.println("Special Ability: " + character.useSpecialAbility());

        System.out.println("\nEquipping with " + themeName + " Set...");
        Weapon weapon = equipmentFactory.createWeapon();
        Armor armor = equipmentFactory.createArmor();

        System.out.println("Weapon: " + weapon.getWeaponInfo());
        System.out.println("Armor: " + armor.getArmorInfo());
    }
}
