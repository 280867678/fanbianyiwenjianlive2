package com.google.android.exoplayer2.extractor.jpeg;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.jpeg.MotionPhotoDescription;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.XmlPullParserUtil;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes.dex */
public final class XmpMotionPhotoDescriptionParser {

    /* renamed from: a */
    public static final String[] f15216a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* renamed from: b */
    public static final String[] f15217b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* renamed from: c */
    public static final String[] f15218c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    @Nullable
    /* renamed from: a */
    public static MotionPhotoDescription m29235a(String str) throws IOException {
        try {
            return m29232b(str);
        } catch (ParserException | NumberFormatException | XmlPullParserException unused) {
            Log.m25592d("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    @Nullable
    /* renamed from: b */
    public static MotionPhotoDescription m29232b(String str) throws XmlPullParserException, IOException {
        XmlPullParser newPullParser = XmlPullParserFactory.newInstance().newPullParser();
        newPullParser.setInput(new StringReader(str));
        newPullParser.next();
        if (XmlPullParserUtil.m25255d(newPullParser, "x:xmpmeta")) {
            long j = -9223372036854775807L;
            ImmutableList<MotionPhotoDescription.ContainerItem> o = ImmutableList.m18412o();
            do {
                newPullParser.next();
                if (XmlPullParserUtil.m25255d(newPullParser, "rdf:Description")) {
                    if (!m29231b(newPullParser)) {
                        return null;
                    }
                    j = m29230c(newPullParser);
                    o = m29234a(newPullParser);
                } else if (XmlPullParserUtil.m25255d(newPullParser, "Container:Directory")) {
                    o = m29233a(newPullParser, "Container", "Item");
                } else if (XmlPullParserUtil.m25255d(newPullParser, "GContainer:Directory")) {
                    o = m29233a(newPullParser, "GContainer", "GContainerItem");
                }
            } while (!XmlPullParserUtil.m25256c(newPullParser, "x:xmpmeta"));
            if (o.isEmpty()) {
                return null;
            }
            return new MotionPhotoDescription(j, o);
        }
        throw new ParserException("Couldn't find xmp metadata");
    }

    /* renamed from: c */
    public static long m29230c(XmlPullParser xmlPullParser) {
        for (String str : f15217b) {
            String a = XmlPullParserUtil.m25259a(xmlPullParser, str);
            if (a != null) {
                long parseLong = Long.parseLong(a);
                if (parseLong == -1) {
                    return -9223372036854775807L;
                }
                return parseLong;
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: a */
    public static ImmutableList<MotionPhotoDescription.ContainerItem> m29234a(XmlPullParser xmlPullParser) {
        for (String str : f15218c) {
            String a = XmlPullParserUtil.m25259a(xmlPullParser, str);
            if (a != null) {
                return ImmutableList.m18425a(new MotionPhotoDescription.ContainerItem("image/jpeg", "Primary", 0L, 0L), new MotionPhotoDescription.ContainerItem("video/mp4", "MotionPhoto", Long.parseLong(a), 0L));
            }
        }
        return ImmutableList.m18412o();
    }

    /* renamed from: a */
    public static ImmutableList<MotionPhotoDescription.ContainerItem> m29233a(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        ImmutableList.Builder n = ImmutableList.m18413n();
        String concat = String.valueOf(str).concat(":Item");
        String concat2 = String.valueOf(str).concat(":Directory");
        do {
            xmlPullParser.next();
            if (XmlPullParserUtil.m25255d(xmlPullParser, concat)) {
                String concat3 = String.valueOf(str2).concat(":Mime");
                String concat4 = String.valueOf(str2).concat(":Semantic");
                String concat5 = String.valueOf(str2).concat(":Length");
                String concat6 = String.valueOf(str2).concat(":Padding");
                String a = XmlPullParserUtil.m25259a(xmlPullParser, concat3);
                String a2 = XmlPullParserUtil.m25259a(xmlPullParser, concat4);
                String a3 = XmlPullParserUtil.m25259a(xmlPullParser, concat5);
                String a4 = XmlPullParserUtil.m25259a(xmlPullParser, concat6);
                if (a == null || a2 == null) {
                    return ImmutableList.m18412o();
                }
                n.mo18319a((ImmutableList.Builder) new MotionPhotoDescription.ContainerItem(a, a2, a3 != null ? Long.parseLong(a3) : 0L, a4 != null ? Long.parseLong(a4) : 0L));
            }
        } while (!XmlPullParserUtil.m25256c(xmlPullParser, concat2));
        return n.m18411a();
    }

    /* renamed from: b */
    public static boolean m29231b(XmlPullParser xmlPullParser) {
        for (String str : f15216a) {
            String a = XmlPullParserUtil.m25259a(xmlPullParser, str);
            if (a != null) {
                return Integer.parseInt(a) == 1;
            }
        }
        return false;
    }
}
