package dev.eternal.threshold.entity;

import dev.eternal.threshold.EternalThresholdMod;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class ModBosses {
    // Первородный Голем (Страж Подземных Врат) — HP: 950, Armor: 14, Damage: 16, Altar: Обелиск Первого Круга
    public static final EntityType<ModBossEntity> PRIMORDIAL_GOLEM = registerBoss("primordial_golem", 1.4F, 2.8F, BossBar.Color.PURPLE, ModBossEntity.BossArchetype.PRIMORDIAL, "Рунный щит пробуждён! Каменный титан ускоряется.", "Ярость Первого Круга! Сейсмические рывки учащаются.");

    // Сильвара (Хранительница Моха) — HP: 2200, Armor: 18, Damage: 24
    public static final EntityType<ModBossEntity> SILVARA_WARDEN = registerBoss("silvara_warden", 1.4F, 2.8F, BossBar.Color.GREEN, ModBossEntity.BossArchetype.SYLVAN, "Цветение порчи! Ядовитые споры заполняют поляну.", "Гнев Древней Чащи! Духи леса идут в наступление.");

    // Астральный Ловец (Гончая Лунной Тени) — HP: 3400, Armor: 20, Damage: 30, Altar: Лунный Алтарь Шпилей
    public static final EntityType<ModBossEntity> ASTRAL_STALKER = registerBoss("astral_stalker", 1.4F, 2.8F, BossBar.Color.PURPLE, ModBossEntity.BossArchetype.ASTRAL, "Звёздный шторм! Астральный Ловец рвёт пространство.", "Полнолуние Охоты! Бесконечные скачки за спину.");

    // Игнис (Архимаг Пепла) — HP: 6500, Armor: 26, Damage: 42
    public static final EntityType<ModBossEntity> IGNIS_ARCHMAGE = registerBoss("ignis_archmage", 1.4F, 2.8F, BossBar.Color.RED, ModBossEntity.BossArchetype.PYRO, "Магмовый вихрь! Небо охватывает пламя.", "Сверхновая Пепла! Сплошной град метеоров.");

    // Шлаковый Колосс (Машина Кузни) — HP: 7800, Armor: 34, Damage: 46
    public static final EntityType<ModBossEntity> SLAG_COLOSSUS = registerBoss("slag_colossus", 1.4F, 2.8F, BossBar.Color.RED, ModBossEntity.BossArchetype.SLAG, "Перегрузка котла! Расплавленный пар вырывается наружу.", "Критическое давление! Серии гидравлических таранов.");

    // Костяной Левиафан (Древний Пожиратель Костей) — HP: 9600, Armor: 36, Damage: 54, Altar: Костяной Алтарь
    public static final EntityType<ModBossEntity> BONE_LEVIATHAN = registerBoss("bone_leviathan", 1.4F, 2.8F, BossBar.Color.WHITE, ModBossEntity.BossArchetype.BONE_LEVIATHAN, "Проклятый рёв! Скелеты-копейщики поднимаются из земли.", "Ярость Левиафана! Подземные рывки без передышки.");

    // Автоматон Хроноса (Инженерный Судия) — HP: 13500, Armor: 42, Damage: 62
    public static final EntityType<ModBossEntity> CHRONOS_AUTOMATON = registerBoss("chronos_automaton", 1.4F, 2.8F, BossBar.Color.BLUE, ModBossEntity.BossArchetype.CHRONOS, "Временной откат! Часовой механизм лечит корпус.", "Пробой ядра! Искажение времени ускоряется.");

    // Архивариус Эфира (Хранитель Формул) — HP: 15200, Armor: 38, Damage: 68
    public static final EntityType<ModBossEntity> ETHER_ARCHIVIST = registerBoss("ether_archivist", 1.4F, 2.8F, BossBar.Color.PURPLE, ModBossEntity.BossArchetype.ARCHIVIST, "Раскол архива! Вихрь запретных страниц.", "Безумие Глифов! Телепортации и спирали маны.");

    // Архонт Зеркал (Владыка Иллюзий) — HP: 21500, Armor: 48, Damage: 84, Altar: Зеркальный Алтарь
    public static final EntityType<ModBossEntity> MIRROR_ARCHON = registerBoss("mirror_archon", 1.4F, 2.8F, BossBar.Color.PINK, ModBossEntity.BossArchetype.MIRROR, "Осколочный дождь! Пространство дробится.", "Разбитое Зазеркалье! Бесконечные отражения.");

    // Пожиратель Бездны (Ужас Внешнего Разлома) — HP: 24500, Armor: 52, Damage: 89, Altar: Алтарь Бездны
    public static final EntityType<ModBossEntity> ABYSS_DEVOURER = registerBoss("abyss_devourer", 1.4F, 2.8F, BossBar.Color.PURPLE, ModBossEntity.BossArchetype.ABYSS, "Раскрытая пасть! Свет звёзд гаснет.", "Сингулярность голода! Ничто не устоит перед воронкой.");

    // Судья Пантеона (Страж Двойного Предела) — HP: 26000, Armor: 56, Damage: 92, Altar: Алтарь Весов Пантеона
    public static final EntityType<ModBossEntity> PANTHEON_ARBITER = registerBoss("pantheon_arbiter", 1.4F, 2.8F, BossBar.Color.YELLOW, ModBossEntity.BossArchetype.ARBITER, "Щит Тишины! Бедроковые молнии сходят с небес.", "Вердикт! Серия выпадов света и тьмы.");

    // Люцифер (Владыка Геенны · Дьявол) — HP: 48000, Armor: 72, Damage: 135, Altar: Базальтовый Алтарь Геенны
    public static final EntityType<ModBossEntity> LUCIFER_DEVIL = registerBoss("lucifer_devil", 2.4F, 4.2F, BossBar.Color.RED, ModBossEntity.BossArchetype.DEVIL, "Крылья затмения! Люцифер обрушивает метеоры тьмы.", "ВОПЛОЩЕНИЕ БЕЗДНЫ! Арена горит огнём душ, урон и скорость максимальны!");

    // Элохим (Архитектор Света · Бог) — HP: 64000, Armor: 84, Damage: 165, Altar: Небесный Алтарь Творца
    public static final EntityType<ModBossEntity> ELOHIM_GOD = registerBoss("elohim_god", 2.4F, 4.2F, BossBar.Color.YELLOW, ModBossEntity.BossArchetype.GOD, "Хор серафимов! Ангельские стражи вступают в бой.", "ПЕРЕКРОЙКА МИРА! Гравитация рушится, молнии рвут небеса!");

    // Ледяной Титан Борей (Король Вечной Стужи) — HP: 4600, Armor: 24, Damage: 34, Altar: Ледяной Алтарь Вершин
    public static final EntityType<ModBossEntity> FROST_TITAN = registerBoss("frost_titan", 1.4F, 2.8F, BossBar.Color.BLUE, ModBossEntity.BossArchetype.FROST, "Панцирь Вечной Стужи! Вьюга усиливается.", "Абсолютный ноль! Ледяные кольца рвут броню.");

    // Железная Матриарх (Повелительница Плавильни) — HP: 11400, Armor: 40, Damage: 56, Altar: Алтарь Плавильни
    public static final EntityType<ModBossEntity> IRON_MATRIARCH = registerBoss("iron_matriarch", 1.4F, 2.8F, BossBar.Color.WHITE, ModBossEntity.BossArchetype.IRON_SWARM, "Расплавленное ядро! Дроны-камикадзе выпущены.", "Магнитный коллапс! Арена притягивает металл.");

    // Чумной Оракул Мор (Вестник Костяной Эпидемии) — HP: 14800, Armor: 38, Damage: 60, Altar: Алтарь Заражённого Купола
    public static final EntityType<ModBossEntity> PLAGUE_ORACLE = registerBoss("plague_oracle", 1.4F, 2.8F, BossBar.Color.GREEN, ModBossEntity.BossArchetype.PLAGUE, "Зов некроманта! Склянки ихора заражают арену.", "Пандемия Мора! Яд разъедает саму броню.");

    // Плазменный Серафим (Страж Реакторного Ядра) — HP: 18900, Armor: 46, Damage: 74
    public static final EntityType<ModBossEntity> PLASMA_SERAPH = registerBoss("plasma_seraph", 1.4F, 2.8F, BossBar.Color.BLUE, ModBossEntity.BossArchetype.PLASMA, "Коллапс ядра! Цепные молнии бьют по всей арене.", "Плазменный шторм! Разряды не прекращаются.");

    // Рыцарь Затмения (Дуэлянт Чёрного Зеркала) — HP: 23200, Armor: 52, Damage: 88, Altar: Алтарь Чёрного Зеркала
    public static final EntityType<ModBossEntity> ECLIPSE_KNIGHT = registerBoss("eclipse_knight", 1.4F, 2.8F, BossBar.Color.PINK, ModBossEntity.BossArchetype.ECLIPSE, "Солнечный раскол! Поле боя окутывает затмение.", "Апокалипсис тени! Молнии и двойные выпады.");

    // Архистратиг Гавриил (Командующий Небесного Воинства) — HP: 39500, Armor: 68, Damage: 122, Altar: Алтарь Семи Печатей
    public static final EntityType<ModBossEntity> SERAPH_COMMANDER = registerBoss("seraph_commander", 1.4F, 2.8F, BossBar.Color.YELLOW, ModBossEntity.BossArchetype.SERAPH, "Крылья суда! Перья истинного урона заполняют небо.", "Гнев Архистратига! Сверхзвуковой таран света.");

    private static EntityType<ModBossEntity> registerBoss(
            String name,
            float width,
            float height,
            BossBar.Color barColor,
            ModBossEntity.BossArchetype archetype,
            String phase2Text,
            String phase3Text
    ) {
        return Registry.register(
                Registries.ENTITY_TYPE,
                EternalThresholdMod.id(name),
                FabricEntityTypeBuilder.<ModBossEntity>create(SpawnGroup.MONSTER, (type, world) -> new ModBossEntity(type, world, barColor, archetype, phase2Text, phase3Text))
                        .dimensions(EntityDimensions.fixed(width, height))
                        .fireImmune()
                        .build()
        );
    }

    public static void register() {
        FabricDefaultAttributeRegistry.register(PRIMORDIAL_GOLEM, HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 950.0D)
                .add(EntityAttributes.GENERIC_ARMOR, 14.0D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 16.0D)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.9D));
        FabricDefaultAttributeRegistry.register(SILVARA_WARDEN, HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 2200.0D)
                .add(EntityAttributes.GENERIC_ARMOR, 18.0D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 24.0D)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.9D));
        FabricDefaultAttributeRegistry.register(ASTRAL_STALKER, HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 3400.0D)
                .add(EntityAttributes.GENERIC_ARMOR, 20.0D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 30.0D)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.9D));
        FabricDefaultAttributeRegistry.register(IGNIS_ARCHMAGE, HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 6500.0D)
                .add(EntityAttributes.GENERIC_ARMOR, 26.0D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 42.0D)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.9D));
        FabricDefaultAttributeRegistry.register(SLAG_COLOSSUS, HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 7800.0D)
                .add(EntityAttributes.GENERIC_ARMOR, 34.0D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 46.0D)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.9D));
        FabricDefaultAttributeRegistry.register(BONE_LEVIATHAN, HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 9600.0D)
                .add(EntityAttributes.GENERIC_ARMOR, 36.0D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 54.0D)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.9D));
        FabricDefaultAttributeRegistry.register(CHRONOS_AUTOMATON, HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 13500.0D)
                .add(EntityAttributes.GENERIC_ARMOR, 42.0D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 62.0D)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.9D));
        FabricDefaultAttributeRegistry.register(ETHER_ARCHIVIST, HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 15200.0D)
                .add(EntityAttributes.GENERIC_ARMOR, 38.0D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 68.0D)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.9D));
        FabricDefaultAttributeRegistry.register(MIRROR_ARCHON, HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 21500.0D)
                .add(EntityAttributes.GENERIC_ARMOR, 48.0D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 84.0D)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.9D));
        FabricDefaultAttributeRegistry.register(ABYSS_DEVOURER, HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 24500.0D)
                .add(EntityAttributes.GENERIC_ARMOR, 52.0D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 89.0D)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.9D));
        FabricDefaultAttributeRegistry.register(PANTHEON_ARBITER, HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 26000.0D)
                .add(EntityAttributes.GENERIC_ARMOR, 56.0D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 92.0D)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.9D));
        FabricDefaultAttributeRegistry.register(LUCIFER_DEVIL, HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 48000.0D)
                .add(EntityAttributes.GENERIC_ARMOR, 72.0D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 135.0D)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.9D));
        FabricDefaultAttributeRegistry.register(ELOHIM_GOD, HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 64000.0D)
                .add(EntityAttributes.GENERIC_ARMOR, 84.0D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 165.0D)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.9D));
        FabricDefaultAttributeRegistry.register(FROST_TITAN, HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 4600.0D)
                .add(EntityAttributes.GENERIC_ARMOR, 24.0D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 34.0D)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.9D));
        FabricDefaultAttributeRegistry.register(IRON_MATRIARCH, HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 11400.0D)
                .add(EntityAttributes.GENERIC_ARMOR, 40.0D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 56.0D)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.9D));
        FabricDefaultAttributeRegistry.register(PLAGUE_ORACLE, HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 14800.0D)
                .add(EntityAttributes.GENERIC_ARMOR, 38.0D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 60.0D)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.9D));
        FabricDefaultAttributeRegistry.register(PLASMA_SERAPH, HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 18900.0D)
                .add(EntityAttributes.GENERIC_ARMOR, 46.0D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 74.0D)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.9D));
        FabricDefaultAttributeRegistry.register(ECLIPSE_KNIGHT, HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 23200.0D)
                .add(EntityAttributes.GENERIC_ARMOR, 52.0D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 88.0D)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.9D));
        FabricDefaultAttributeRegistry.register(SERAPH_COMMANDER, HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 39500.0D)
                .add(EntityAttributes.GENERIC_ARMOR, 68.0D)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 122.0D)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.9D));
        EternalThresholdMod.LOGGER.info("Registered {} Calamity-style bosses across {} dimensions", 19, 10);
    }
}
