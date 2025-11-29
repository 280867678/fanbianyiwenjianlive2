package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.extractor.mp4.MetadataUtil;

/* loaded from: classes6.dex */
public final class zzacb {
    @VisibleForTesting
    public static final String[] zza = {"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};
    public static final /* synthetic */ int zzb = 0;

    @Nullable
    public static zzdc zza(zzfd zzfdVar) {
        String str;
        int zzc = zzfdVar.zzc() + zzfdVar.zze();
        int zze = zzfdVar.zze();
        int i = (zze >> 24) & 255;
        zzdc zzdcVar = null;
        try {
            if (i == 169 || i == 253) {
                int i2 = zze & 16777215;
                if (i2 == 6516084) {
                    int zze2 = zzfdVar.zze();
                    if (zzfdVar.zze() == 1684108385) {
                        zzfdVar.zzG(8);
                        String zzw = zzfdVar.zzw(zze2 - 16);
                        zzdcVar = new zzzn("und", zzw, zzw);
                    } else {
                        String zzf = zzabn.zzf(zze);
                        if (zzf.length() != 0) {
                            "Failed to parse comment attribute: ".concat(zzf);
                        } else {
                            new String("Failed to parse comment attribute: ");
                        }
                    }
                    return zzdcVar;
                } else if (i2 == 7233901 || i2 == 7631467) {
                    return zze(zze, "TIT2", zzfdVar);
                } else {
                    if (i2 == 6516589 || i2 == 7828084) {
                        return zze(zze, "TCOM", zzfdVar);
                    }
                    if (i2 == 6578553) {
                        return zze(zze, "TDRC", zzfdVar);
                    }
                    if (i2 == 4280916) {
                        return zze(zze, "TPE1", zzfdVar);
                    }
                    if (i2 == 7630703) {
                        return zze(zze, "TSSE", zzfdVar);
                    }
                    if (i2 == 6384738) {
                        return zze(zze, "TALB", zzfdVar);
                    }
                    if (i2 == 7108978) {
                        return zze(zze, "USLT", zzfdVar);
                    }
                    if (i2 == 6776174) {
                        return zze(zze, "TCON", zzfdVar);
                    }
                    if (i2 == 6779504) {
                        return zze(zze, "TIT1", zzfdVar);
                    }
                }
            } else if (zze == 1735291493) {
                int zzb2 = zzb(zzfdVar);
                String str2 = (zzb2 <= 0 || zzb2 > 192) ? null : zza[zzb2 - 1];
                if (str2 != null) {
                    zzdcVar = new zzaac("TCON", null, str2);
                }
                return zzdcVar;
            } else if (zze == 1684632427) {
                return zzd(MetadataUtil.TYPE_DISK_NUMBER, "TPOS", zzfdVar);
            } else {
                if (zze == 1953655662) {
                    return zzd(MetadataUtil.TYPE_TRACK_NUMBER, "TRCK", zzfdVar);
                }
                if (zze == 1953329263) {
                    return zzc(MetadataUtil.TYPE_TEMPO, "TBPM", zzfdVar, true, false);
                }
                if (zze == 1668311404) {
                    return zzc(MetadataUtil.TYPE_COMPILATION, "TCMP", zzfdVar, true, true);
                }
                if (zze == 1668249202) {
                    int zze3 = zzfdVar.zze();
                    if (zzfdVar.zze() == 1684108385) {
                        int zze4 = zzfdVar.zze() & 16777215;
                        if (zze4 == 13) {
                            str = "image/jpeg";
                        } else if (zze4 == 14) {
                            str = "image/png";
                            zze4 = 14;
                        } else {
                            str = null;
                        }
                        if (str == null) {
                            StringBuilder sb = new StringBuilder(41);
                            sb.append("Unrecognized cover art flags: ");
                            sb.append(zze4);
                            sb.toString();
                        } else {
                            zzfdVar.zzG(4);
                            int i3 = zze3 - 16;
                            byte[] bArr = new byte[i3];
                            zzfdVar.zzB(bArr, 0, i3);
                            zzdcVar = new zzzf(str, null, 3, bArr);
                        }
                    }
                    return zzdcVar;
                } else if (zze == 1631670868) {
                    return zze(MetadataUtil.TYPE_ALBUM_ARTIST, "TPE2", zzfdVar);
                } else {
                    if (zze == 1936682605) {
                        return zze(MetadataUtil.TYPE_SORT_TRACK_NAME, "TSOT", zzfdVar);
                    }
                    if (zze == 1936679276) {
                        return zze(MetadataUtil.TYPE_SORT_ALBUM, "TSO2", zzfdVar);
                    }
                    if (zze == 1936679282) {
                        return zze(MetadataUtil.TYPE_SORT_ARTIST, "TSOA", zzfdVar);
                    }
                    if (zze == 1936679265) {
                        return zze(MetadataUtil.TYPE_SORT_ALBUM_ARTIST, "TSOP", zzfdVar);
                    }
                    if (zze == 1936679791) {
                        return zze(MetadataUtil.TYPE_SORT_COMPOSER, "TSOC", zzfdVar);
                    }
                    if (zze == 1920233063) {
                        return zzc(MetadataUtil.TYPE_RATING, "ITUNESADVISORY", zzfdVar, false, false);
                    }
                    if (zze == 1885823344) {
                        return zzc(MetadataUtil.TYPE_GAPLESS_ALBUM, "ITUNESGAPLESS", zzfdVar, false, true);
                    }
                    if (zze == 1936683886) {
                        return zze(MetadataUtil.TYPE_TV_SORT_SHOW, "TVSHOWSORT", zzfdVar);
                    }
                    if (zze == 1953919848) {
                        return zze(MetadataUtil.TYPE_TV_SHOW, "TVSHOW", zzfdVar);
                    }
                    if (zze == 757935405) {
                        String str3 = null;
                        String str4 = null;
                        int i4 = -1;
                        int i5 = -1;
                        while (zzfdVar.zzc() < zzc) {
                            i4 = zzfdVar.zzc();
                            int zze5 = zzfdVar.zze();
                            int zze6 = zzfdVar.zze();
                            zzfdVar.zzG(4);
                            if (zze6 == 1835360622) {
                                str3 = zzfdVar.zzw(zze5 - 12);
                            } else if (zze6 == 1851878757) {
                                str4 = zzfdVar.zzw(zze5 - 12);
                            } else {
                                if (zze6 == 1684108385) {
                                    i5 = zze5;
                                }
                                if (zze6 != 1684108385) {
                                }
                                zzfdVar.zzG(zze5 - 12);
                            }
                        }
                        if (!(str3 == null || str4 == null || i4 == -1)) {
                            zzfdVar.zzF(i4);
                            zzfdVar.zzG(16);
                            zzdcVar = new zzzw(str3, str4, zzfdVar.zzw(i5 - 16));
                        }
                        return zzdcVar;
                    }
                }
            }
            String zzf2 = zzabn.zzf(zze);
            if (zzf2.length() != 0) {
                "Skipped unknown metadata entry: ".concat(zzf2);
            } else {
                new String("Skipped unknown metadata entry: ");
            }
            return null;
        } finally {
            zzfdVar.zzF(zzc);
        }
    }

    public static int zzb(zzfd zzfdVar) {
        zzfdVar.zzG(4);
        if (zzfdVar.zze() != 1684108385) {
            return -1;
        }
        zzfdVar.zzG(8);
        return zzfdVar.zzk();
    }

    @Nullable
    public static zzzu zzc(int i, String str, zzfd zzfdVar, boolean z, boolean z2) {
        int zzb2 = zzb(zzfdVar);
        if (z2) {
            zzb2 = Math.min(1, zzb2);
        }
        if (zzb2 < 0) {
            String zzf = zzabn.zzf(i);
            if (zzf.length() != 0) {
                "Failed to parse uint8 attribute: ".concat(zzf);
            } else {
                new String("Failed to parse uint8 attribute: ");
            }
            return null;
        } else if (z) {
            return new zzaac(str, null, Integer.toString(zzb2));
        } else {
            return new zzzn("und", str, Integer.toString(zzb2));
        }
    }

    @Nullable
    public static zzaac zzd(int i, String str, zzfd zzfdVar) {
        int zze = zzfdVar.zze();
        if (zzfdVar.zze() == 1684108385 && zze >= 22) {
            zzfdVar.zzG(10);
            int zzo = zzfdVar.zzo();
            if (zzo > 0) {
                StringBuilder sb = new StringBuilder(11);
                sb.append(zzo);
                String sb2 = sb.toString();
                int zzo2 = zzfdVar.zzo();
                if (zzo2 > 0) {
                    StringBuilder sb3 = new StringBuilder(sb2.length() + 12);
                    sb3.append(sb2);
                    sb3.append("/");
                    sb3.append(zzo2);
                    sb2 = sb3.toString();
                }
                return new zzaac(str, null, sb2);
            }
        }
        String zzf = zzabn.zzf(i);
        if (zzf.length() != 0) {
            "Failed to parse index/count attribute: ".concat(zzf);
        } else {
            new String("Failed to parse index/count attribute: ");
        }
        return null;
    }

    @Nullable
    public static zzaac zze(int i, String str, zzfd zzfdVar) {
        int zze = zzfdVar.zze();
        if (zzfdVar.zze() == 1684108385) {
            zzfdVar.zzG(8);
            return new zzaac(str, null, zzfdVar.zzw(zze - 16));
        }
        String zzf = zzabn.zzf(i);
        if (zzf.length() != 0) {
            "Failed to parse text attribute: ".concat(zzf);
        } else {
            new String("Failed to parse text attribute: ");
        }
        return null;
    }
}
