package com.tencent.cos.xml.model.tag.pic;

import com.tencent.qcloud.qcloudxml.core.ChildElementBinder;
import com.tencent.qcloud.qcloudxml.core.IXmlAdapter;
import java.io.IOException;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes2.dex */
public class ImageInfo$$XmlAdapter implements IXmlAdapter<ImageInfo> {
    public HashMap<String, ChildElementBinder<ImageInfo>> childElementBinders = new HashMap<>();

    /* compiled from: ImageInfo$$XmlAdapter.java */
    /* renamed from: com.tencent.cos.xml.model.tag.pic.ImageInfo$$XmlAdapter$a */
    /* loaded from: classes2.dex */
    public class C3363a implements ChildElementBinder<ImageInfo> {
        public C3363a(ImageInfo$$XmlAdapter imageInfo$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, ImageInfo imageInfo) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            imageInfo.format = xmlPullParser.getText();
        }
    }

    /* compiled from: ImageInfo$$XmlAdapter.java */
    /* renamed from: com.tencent.cos.xml.model.tag.pic.ImageInfo$$XmlAdapter$b */
    /* loaded from: classes2.dex */
    public class C3364b implements ChildElementBinder<ImageInfo> {
        public C3364b(ImageInfo$$XmlAdapter imageInfo$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, ImageInfo imageInfo) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            imageInfo.width = Integer.parseInt(xmlPullParser.getText());
        }
    }

    /* compiled from: ImageInfo$$XmlAdapter.java */
    /* renamed from: com.tencent.cos.xml.model.tag.pic.ImageInfo$$XmlAdapter$c */
    /* loaded from: classes2.dex */
    public class C3365c implements ChildElementBinder<ImageInfo> {
        public C3365c(ImageInfo$$XmlAdapter imageInfo$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, ImageInfo imageInfo) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            imageInfo.height = Integer.parseInt(xmlPullParser.getText());
        }
    }

    /* compiled from: ImageInfo$$XmlAdapter.java */
    /* renamed from: com.tencent.cos.xml.model.tag.pic.ImageInfo$$XmlAdapter$d */
    /* loaded from: classes2.dex */
    public class C3366d implements ChildElementBinder<ImageInfo> {
        public C3366d(ImageInfo$$XmlAdapter imageInfo$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, ImageInfo imageInfo) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            imageInfo.quality = Integer.parseInt(xmlPullParser.getText());
        }
    }

    /* compiled from: ImageInfo$$XmlAdapter.java */
    /* renamed from: com.tencent.cos.xml.model.tag.pic.ImageInfo$$XmlAdapter$e */
    /* loaded from: classes2.dex */
    public class C3367e implements ChildElementBinder<ImageInfo> {
        public C3367e(ImageInfo$$XmlAdapter imageInfo$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, ImageInfo imageInfo) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            imageInfo.ave = xmlPullParser.getText();
        }
    }

    /* compiled from: ImageInfo$$XmlAdapter.java */
    /* renamed from: com.tencent.cos.xml.model.tag.pic.ImageInfo$$XmlAdapter$f */
    /* loaded from: classes2.dex */
    public class C3368f implements ChildElementBinder<ImageInfo> {
        public C3368f(ImageInfo$$XmlAdapter imageInfo$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, ImageInfo imageInfo) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            imageInfo.orientation = Integer.parseInt(xmlPullParser.getText());
        }
    }

    public ImageInfo$$XmlAdapter() {
        this.childElementBinders.put("Format", new C3363a(this));
        this.childElementBinders.put("Width", new C3364b(this));
        this.childElementBinders.put("Height", new C3365c(this));
        this.childElementBinders.put("Quality", new C3366d(this));
        this.childElementBinders.put("Ave", new C3367e(this));
        this.childElementBinders.put("Orientation", new C3368f(this));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tencent.qcloud.qcloudxml.core.IXmlAdapter
    public ImageInfo fromXml(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        ImageInfo imageInfo = new ImageInfo();
        int eventType = xmlPullParser.getEventType();
        while (eventType != 1) {
            if (eventType == 2) {
                ChildElementBinder<ImageInfo> childElementBinder = this.childElementBinders.get(xmlPullParser.getName());
                if (childElementBinder != null) {
                    childElementBinder.fromXml(xmlPullParser, imageInfo);
                }
            } else if (eventType == 3 && "ImageInfo".equalsIgnoreCase(xmlPullParser.getName())) {
                return imageInfo;
            }
            eventType = xmlPullParser.next();
        }
        return imageInfo;
    }

    public void toXml(XmlSerializer xmlSerializer, ImageInfo imageInfo) throws IOException, XmlPullParserException {
        if (imageInfo != null) {
            xmlSerializer.startTag("", "ImageInfo");
            xmlSerializer.startTag("", "Format");
            xmlSerializer.text(String.valueOf(imageInfo.format));
            xmlSerializer.endTag("", "Format");
            xmlSerializer.startTag("", "Width");
            xmlSerializer.text(String.valueOf(imageInfo.width));
            xmlSerializer.endTag("", "Width");
            xmlSerializer.startTag("", "Height");
            xmlSerializer.text(String.valueOf(imageInfo.height));
            xmlSerializer.endTag("", "Height");
            xmlSerializer.startTag("", "Quality");
            xmlSerializer.text(String.valueOf(imageInfo.quality));
            xmlSerializer.endTag("", "Quality");
            xmlSerializer.startTag("", "Ave");
            xmlSerializer.text(String.valueOf(imageInfo.ave));
            xmlSerializer.endTag("", "Ave");
            xmlSerializer.startTag("", "Orientation");
            xmlSerializer.text(String.valueOf(imageInfo.orientation));
            xmlSerializer.endTag("", "Orientation");
            xmlSerializer.endTag("", "ImageInfo");
        }
    }
}
