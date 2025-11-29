package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes6.dex */
public final class zzyu {
    public static final String[] zza = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] zzb = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] zzc = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    @Nullable
    public static zzyq zza(String str) throws IOException {
        long j;
        try {
            XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
            newPullParser.setInput(new StringReader(str));
            newPullParser.next();
            if (zzfo.zzc(newPullParser, "x:xmpmeta")) {
                zzfss<zzyp> zzo = zzfss.zzo();
                long j2 = -9223372036854775807L;
                do {
                    newPullParser.next();
                    if (zzfo.zzc(newPullParser, "rdf:Description")) {
                        String[] strArr = zza;
                        int i = 0;
                        for (int i2 = 0; i2 < 4; i2++) {
                            String zza2 = zzfo.zza(newPullParser, strArr[i2]);
                            if (zza2 != null) {
                                if (Integer.parseInt(zza2) != 1) {
                                    return null;
                                } else {
                                    String[] strArr2 = zzb;
                                    int i3 = 0;
                                    while (true) {
                                        if (i3 >= 4) {
                                            break;
                                        }
                                        String zza3 = zzfo.zza(newPullParser, strArr2[i3]);
                                        if (zza3 != null) {
                                            j = Long.parseLong(zza3);
                                            if (j == -1) {
                                            }
                                        } else {
                                            i3++;
                                        }
                                    }
                                    j = -9223372036854775807L;
                                    String[] strArr3 = zzc;
                                    while (true) {
                                        if (i >= 2) {
                                            zzo = zzfss.zzo();
                                            break;
                                        }
                                        String zza4 = zzfo.zza(newPullParser, strArr3[i]);
                                        if (zza4 != null) {
                                            zzo = zzfss.zzq(new zzyp("image/jpeg", "Primary", 0L, 0L), new zzyp(MimeTypes.VIDEO_MP4, "MotionPhoto", Long.parseLong(zza4), 0L));
                                            break;
                                        }
                                        i++;
                                    }
                                    j2 = j;
                                }
                            }
                        }
                        return null;
                    } else if (zzfo.zzc(newPullParser, "Container:Directory")) {
                        zzo = zzb(newPullParser, "Container", "Item");
                    } else if (zzfo.zzc(newPullParser, "GContainer:Directory")) {
                        zzo = zzb(newPullParser, "GContainer", "GContainerItem");
                    }
                } while (!zzfo.zzb(newPullParser, "x:xmpmeta"));
                if (zzo.isEmpty()) {
                    return null;
                }
                return new zzyq(j2, zzo);
            }
            throw zzbj.zza("Couldn't find xmp metadata", null);
        } catch (zzbj | NumberFormatException | XmlPullParserException unused) {
            return null;
        }
    }

    public static zzfss<zzyp> zzb(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        zzfsp zzi = zzfss.zzi();
        String concat = str.concat(":Item");
        String concat2 = str.concat(":Directory");
        do {
            xmlPullParser.next();
            if (zzfo.zzc(xmlPullParser, concat)) {
                String concat3 = str2.concat(":Mime");
                String concat4 = str2.concat(":Semantic");
                String concat5 = str2.concat(":Length");
                String concat6 = str2.concat(":Padding");
                String zza2 = zzfo.zza(xmlPullParser, concat3);
                String zza3 = zzfo.zza(xmlPullParser, concat4);
                String zza4 = zzfo.zza(xmlPullParser, concat5);
                String zza5 = zzfo.zza(xmlPullParser, concat6);
                if (zza2 == null || zza3 == null) {
                    return zzfss.zzo();
                }
                zzi.zze((zzfsp) new zzyp(zza2, zza3, zza4 != null ? Long.parseLong(zza4) : 0L, zza5 != null ? Long.parseLong(zza5) : 0L));
            }
        } while (!zzfo.zzb(xmlPullParser, concat2));
        return zzi.zzf();
    }
}
