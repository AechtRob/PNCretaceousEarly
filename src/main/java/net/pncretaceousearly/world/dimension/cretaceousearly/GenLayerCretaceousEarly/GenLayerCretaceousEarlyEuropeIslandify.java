package net.pncretaceousearly.world.dimension.cretaceousearly.GenLayerCretaceousEarly;

import net.lepidodendron.util.EnumBiomeTypeCretaceousEarly;
import net.lepidodendron.world.biome.cretaceous.BiomeCretaceousEarly;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

public class GenLayerCretaceousEarlyEuropeIslandify extends GenLayer
{

    public Biome EARLY_CRETACEOUS_RIVER_TETHYS = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_ocean_shore_tethys"));
    public final int EARLY_CRETACEOUS_RIVER_TETHYS_ID =  Biome.getIdForBiome(EARLY_CRETACEOUS_RIVER_TETHYS);

    public Biome CRETACEOUS_OCEAN = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_ocean"));
    public final int CRETACEOUS_OCEAN_ID =  Biome.getIdForBiome(CRETACEOUS_OCEAN);

    public Biome AUS_INLAND_SEA = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_inland_sea_australia"));
    public final int AUS_INLAND_SEA_ID =  Biome.getIdForBiome(AUS_INLAND_SEA);
    public Biome N_AMERICA_INLAND_SEA = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_inland_sea_north_america"));
    public final int N_AMERICA_INLAND_SEA_ID =  Biome.getIdForBiome(N_AMERICA_INLAND_SEA);

    public Biome OCEAN_SHORE_TETHYS = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_ocean_shore_tethys"));
    public final int OCEAN_SHORE_TETHYS_ID =  Biome.getIdForBiome(OCEAN_SHORE_TETHYS);
    public Biome OCEAN_SHORE_ATLANTIC = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_ocean_shore_atlantic"));
    public final int OCEAN_SHORE_ATLANTIC_ID =  Biome.getIdForBiome(OCEAN_SHORE_ATLANTIC);
    public Biome OCEAN_SHORE_SOUTHERN = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_ocean_shore_southern"));
    public final int OCEAN_SHORE_SOUTHERN_ID =  Biome.getIdForBiome(OCEAN_SHORE_SOUTHERN);
    public Biome OCEAN_SHORE_PACIFIC = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_ocean_shore_pacific"));
    public final int OCEAN_SHORE_PACIFIC_ID =  Biome.getIdForBiome(OCEAN_SHORE_PACIFIC);

    public Biome EARLY_CRETACEOUS_BEACH_AFRICA = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_beach_africa"));
    public final int EARLY_CRETACEOUS_BEACH_AFRICA_ID =  Biome.getIdForBiome(EARLY_CRETACEOUS_BEACH_AFRICA);
    public Biome CRETACEOUS_BEACH_AFRICA_ROCKY = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_beach_afroamerica_rocky"));
    public final int CRETACEOUS_BEACH_AFRICA_ROCKY_ID =  Biome.getIdForBiome(CRETACEOUS_BEACH_AFRICA_ROCKY);
    public Biome CRETACEOUS_BEACH_AFRICA_RED = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_beach_afroamerica_red"));
    public final int CRETACEOUS_BEACH_AFRICA_RED_ID =  Biome.getIdForBiome(CRETACEOUS_BEACH_AFRICA_RED);

    public Biome EARLY_CRETACEOUS_BEACH_EUROPE_1 = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_beach_europe_ferny"));
    public final int EARLY_CRETACEOUS_BEACH_EUROPE_1_ID =  Biome.getIdForBiome(EARLY_CRETACEOUS_BEACH_EUROPE_1);
    public Biome EARLY_CRETACEOUS_BEACH_EUROPE_2 = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_beach_europe_dry"));
    public final int EARLY_CRETACEOUS_BEACH_EUROPE_2_ID =  Biome.getIdForBiome(EARLY_CRETACEOUS_BEACH_EUROPE_2);
    public Biome EARLY_CRETACEOUS_BEACH_EUROPE_3 = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_beach_europe_swamp"));
    public final int EARLY_CRETACEOUS_BEACH_EUROPE_3_ID =  Biome.getIdForBiome(EARLY_CRETACEOUS_BEACH_EUROPE_3);
    public Biome EARLY_CRETACEOUS_BEACH_NA_1 = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_beach_namerica_cove"));
    public final int EARLY_CRETACEOUS_BEACH_NA_1_ID =  Biome.getIdForBiome(EARLY_CRETACEOUS_BEACH_NA_1);


    public Biome EARLY_CRETACEOUS_BEACH_ASIA = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_beach_asia"));
    public final int EARLY_CRETACEOUS_BEACH_ASIA_ID =  Biome.getIdForBiome(EARLY_CRETACEOUS_BEACH_ASIA);
    public Biome EARLY_CRETACEOUS_BEACH_AUS = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_beach_australia_antarctica"));
    public final int EARLY_CRETACEOUS_BEACH_AUS_ID =  Biome.getIdForBiome(EARLY_CRETACEOUS_BEACH_AUS);
    public Biome CRETACEOUS_BEACH_ASIA_CRAGGY = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_beach_asia_craggy"));
    public final int CRETACEOUS_BEACH_ASIA_CRAGGY_ID =  Biome.getIdForBiome(CRETACEOUS_BEACH_ASIA_CRAGGY);

    public Biome EARLY_CRETACEOUS_SWAMP_EUROPE = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_europe"));
    public final int EARLY_CRETACEOUS_SWAMP_EUROPE_ID =  Biome.getIdForBiome(EARLY_CRETACEOUS_SWAMP_EUROPE);
    public Biome EARLY_CRETACEOUS_DRY_EUROPE = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_europe_maquis"));
    public final int EARLY_CRETACEOUS_DRY_EUROPE_ID =  Biome.getIdForBiome(EARLY_CRETACEOUS_DRY_EUROPE);
    public Biome EARLY_CRETACEOUS_EUROPE_SWAMP_LAKES_EDGE = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_europe_swamp_lakes_edge"));
    public final int EARLY_CRETACEOUS_EUROPE_SWAMP_LAKES_EDGE_ID =  Biome.getIdForBiome(EARLY_CRETACEOUS_EUROPE_SWAMP_LAKES_EDGE);
    public Biome EARLY_CRETACEOUS_EUROPE_SWAMP_LAKES = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_europe_swamp_lakes"));
    public final int EARLY_CRETACEOUS_EUROPE_SWAMP_LAKES_ID =  Biome.getIdForBiome(EARLY_CRETACEOUS_EUROPE_SWAMP_LAKES);
    public Biome EARLY_CRETACEOUS_FIELD_EUROPE = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_europe_field"));
    public final int EARLY_CRETACEOUS_FIELD_EUROPE_ID =  Biome.getIdForBiome(EARLY_CRETACEOUS_FIELD_EUROPE);
    public Biome EARLY_CRETACEOUS_COPSE_EUROPE = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_europe_field_copse"));
    public final int EARLY_CRETACEOUS_COPSE_EUROPE_ID =  Biome.getIdForBiome(EARLY_CRETACEOUS_COPSE_EUROPE);

    public static Biome N_AMERICA_1 = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_namerica"));
    public final int N_AMERICA_1_ID =  Biome.getIdForBiome(N_AMERICA_1);
    public static Biome N_AMERICA_2 = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_namerica_mountains"));
    public final int N_AMERICA_2_ID =  Biome.getIdForBiome(N_AMERICA_2);
    public static Biome N_AMERICA_3 = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_namerica_foothills"));
    public final int N_AMERICA_3_ID =  Biome.getIdForBiome(N_AMERICA_3);
    public static Biome N_AMERICA_4 = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_namerica_shrubland"));
    public final int N_AMERICA_4_ID =  Biome.getIdForBiome(N_AMERICA_4);
    public static Biome N_AMERICA_5 = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_namerica_shrubland_copse"));
    public final int N_AMERICA_5_ID =  Biome.getIdForBiome(N_AMERICA_5);
    public static Biome N_AMERICA_6 = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_namerica_transition"));
    public final int N_AMERICA_6_ID =  Biome.getIdForBiome(N_AMERICA_6);
    public static Biome N_AMERICA_7 = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_namerica_forest"));
    public final int N_AMERICA_7_ID =  Biome.getIdForBiome(N_AMERICA_7);
    public static Biome N_AMERICA_8 = Biome.REGISTRY.getObject(new ResourceLocation("lepidodendron:cretaceous_early_namerica_lagoons"));
    public final int N_AMERICA_8_ID =  Biome.getIdForBiome(N_AMERICA_8);

    public GenLayerCretaceousEarlyEuropeIslandify(long seed, GenLayer genLayer)
    {
        super(seed);
        this.parent = genLayer;
    }

    public int[] getInts(int areaX, int areaY, int areaWidth, int areaHeight)
    {
        int[] aint = this.parent.getInts(areaX - 1, areaY - 1, areaWidth + 2, areaHeight + 2);
        int[] aint1 = IntCache.getIntCache(areaWidth * areaHeight);

        for (int i = 0; i < areaHeight; ++i)
        {
            for (int j = 0; j < areaWidth; ++j)
            {
                this.initChunkSeed(j + areaX, i + areaY);
                int k = aint[j + 1 + (i + 1) * (areaWidth + 2)];

                if (isEurope(k))
                {
                    int l1 = aint[j + 1 + (i + 1 - 1) * (areaWidth + 2)];
                    int k2 = aint[j + 1 + 1 + (i + 1) * (areaWidth + 2)];
                    int j3 = aint[j + 1 - 1 + (i + 1) * (areaWidth + 2)];
                    int i4 = aint[j + 1 + (i + 1 + 1) * (areaWidth + 2)];

                    if (isEuropeSwamp(k)) {

                        if ((!isEuropeSwamp(l1) && !isOceanOrBeach(l1))
                                || (!isEuropeSwamp(k2) && !isOceanOrBeach(k2))
                                || (!isEuropeSwamp(j3) && !isOceanOrBeach(j3))
                                || (!isEuropeSwamp(i4) && !isOceanOrBeach(i4))
                        ) {
                            aint1[j + i * areaWidth] = EARLY_CRETACEOUS_RIVER_TETHYS_ID;
                        }
                        else {
                            aint1[j + i * areaWidth] = k;
                        }
                    }
                    else if (isEuropeDry(k)) {

                        if ((!isEuropeDry(l1) && !isOceanOrBeach(l1))
                                || (!isEuropeDry(k2) && !isOceanOrBeach(k2))
                                || (!isEuropeDry(j3) && !isOceanOrBeach(j3))
                                || (!isEuropeDry(i4) && !isOceanOrBeach(i4))
                        ) {
                            aint1[j + i * areaWidth] = EARLY_CRETACEOUS_RIVER_TETHYS_ID;
                        }
                        else {
                            aint1[j + i * areaWidth] = k;
                        }
                    }
                    else if (isEuropeField(k)) {

                        if ((!isEuropeField(l1) && !isOceanOrBeach(l1))
                                || (!isEuropeField(k2) && !isOceanOrBeach(k2))
                                || (!isEuropeField(j3) && !isOceanOrBeach(j3))
                                || (!isEuropeField(i4) && !isOceanOrBeach(i4))
                        ) {
                            aint1[j + i * areaWidth] = EARLY_CRETACEOUS_RIVER_TETHYS_ID;
                        }
                        else {
                            aint1[j + i * areaWidth] = k;
                        }
                    }
                    else
                    {
                        aint1[j + i * areaWidth] = k;
                    }
                }
                else
                {
                    aint1[j + i * areaWidth] = k;
                }
            }
        }

        return aint1;
    }

    private boolean isOceanOrBeach(int biomeID) {
        return biomeID == CRETACEOUS_OCEAN_ID
                || biomeID == AUS_INLAND_SEA_ID
                || biomeID == N_AMERICA_INLAND_SEA_ID
                || biomeID == OCEAN_SHORE_TETHYS_ID
                || biomeID == OCEAN_SHORE_ATLANTIC_ID
                || biomeID == OCEAN_SHORE_PACIFIC_ID
                || biomeID == OCEAN_SHORE_SOUTHERN_ID
                || biomeID == EARLY_CRETACEOUS_BEACH_AFRICA_ID
                || biomeID == CRETACEOUS_BEACH_AFRICA_ROCKY_ID
                || biomeID == CRETACEOUS_BEACH_AFRICA_RED_ID
                || biomeID == EARLY_CRETACEOUS_BEACH_EUROPE_1_ID
                || biomeID == EARLY_CRETACEOUS_BEACH_EUROPE_2_ID
                || biomeID == EARLY_CRETACEOUS_BEACH_EUROPE_3_ID
                || biomeID == EARLY_CRETACEOUS_BEACH_NA_1_ID
                || biomeID == EARLY_CRETACEOUS_BEACH_ASIA_ID
                || biomeID == CRETACEOUS_BEACH_ASIA_CRAGGY_ID
                || biomeID == EARLY_CRETACEOUS_BEACH_AUS_ID;
    }

    private boolean isEuropeSwamp(int biomeID) {
        return biomeID == EARLY_CRETACEOUS_SWAMP_EUROPE_ID
                || biomeID == EARLY_CRETACEOUS_EUROPE_SWAMP_LAKES_ID
                || biomeID == EARLY_CRETACEOUS_EUROPE_SWAMP_LAKES_EDGE_ID;
    }

    private boolean isEuropeDry(int biomeID) {
        return biomeID == EARLY_CRETACEOUS_DRY_EUROPE_ID;
    }

    private boolean isEuropeField(int biomeID) {
        return biomeID == EARLY_CRETACEOUS_FIELD_EUROPE_ID
                || biomeID == EARLY_CRETACEOUS_COPSE_EUROPE_ID;
    }

    public boolean isEurope(int i) {
        Biome biome = Biome.getBiome(i);
        if (biome instanceof BiomeCretaceousEarly) {
            BiomeCretaceousEarly biomeC = (BiomeCretaceousEarly) biome;
            return (!isNAmerica(i)) && biomeC.getBiomeType() == EnumBiomeTypeCretaceousEarly.Early_Cretaceous_Euro_America;
        }
        return false;
    }

    public boolean isNAmerica(int i) {
        return i == N_AMERICA_1_ID
                || i == N_AMERICA_2_ID
                || i == N_AMERICA_3_ID
                || i == N_AMERICA_4_ID
                || i == N_AMERICA_5_ID
                || i == N_AMERICA_6_ID
                || i == N_AMERICA_7_ID
                || i == N_AMERICA_8_ID;
    }

}
