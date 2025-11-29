package com.tencent.cos.xml.model.tag.pic;

import com.lzy.okgo.model.HttpHeaders;
import com.tencent.qcloud.qcloudxml.core.ChildElementBinder;
import com.tencent.qcloud.qcloudxml.core.IXmlAdapter;
import java.io.IOException;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* loaded from: classes2.dex */
public class PicObject$$XmlAdapter implements IXmlAdapter<PicObject> {
    public HashMap<String, ChildElementBinder<PicObject>> childElementBinders = new HashMap<>();

    /* compiled from: PicObject$$XmlAdapter.java */
    /* loaded from: classes2.dex */
    public class a implements ChildElementBinder<PicObject> {
        public a(PicObject$$XmlAdapter picObject$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, PicObject picObject) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            picObject.key = xmlPullParser.getText();
        }
    }

    /* compiled from: PicObject$$XmlAdapter.java */
    /* loaded from: classes2.dex */
    public class b implements ChildElementBinder<PicObject> {
        public b(PicObject$$XmlAdapter picObject$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, PicObject picObject) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            picObject.location = xmlPullParser.getText();
        }
    }

    /* compiled from: PicObject$$XmlAdapter.java */
    /* loaded from: classes2.dex */
    public class c implements ChildElementBinder<PicObject> {
        public c(PicObject$$XmlAdapter picObject$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, PicObject picObject) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            picObject.format = xmlPullParser.getText();
        }
    }

    /* compiled from: PicObject$$XmlAdapter.java */
    /* loaded from: classes2.dex */
    public class d implements ChildElementBinder<PicObject> {
        public d(PicObject$$XmlAdapter picObject$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, PicObject picObject) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            picObject.width = Integer.parseInt(xmlPullParser.getText());
        }
    }

    /* compiled from: PicObject$$XmlAdapter.java */
    /* loaded from: classes2.dex */
    public class e implements ChildElementBinder<PicObject> {
        public e(PicObject$$XmlAdapter picObject$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, PicObject picObject) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            picObject.height = Integer.parseInt(xmlPullParser.getText());
        }
    }

    /* compiled from: PicObject$$XmlAdapter.java */
    /* loaded from: classes2.dex */
    public class f implements ChildElementBinder<PicObject> {
        public f(PicObject$$XmlAdapter picObject$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, PicObject picObject) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            picObject.size = Integer.parseInt(xmlPullParser.getText());
        }
    }

    /* compiled from: PicObject$$XmlAdapter.java */
    /* loaded from: classes2.dex */
    public class g implements ChildElementBinder<PicObject> {
        public g(PicObject$$XmlAdapter picObject$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, PicObject picObject) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            picObject.quality = Integer.parseInt(xmlPullParser.getText());
        }
    }

    /* compiled from: PicObject$$XmlAdapter.java */
    /* loaded from: classes2.dex */
    public class h implements ChildElementBinder<PicObject> {
        public h(PicObject$$XmlAdapter picObject$$XmlAdapter) {
        }

        /* renamed from: a */
        public void fromXml(XmlPullParser xmlPullParser, PicObject picObject) throws IOException, XmlPullParserException {
            xmlPullParser.next();
            picObject.etag = xmlPullParser.getText();
        }
    }

    public PicObject$$XmlAdapter() {
        this.childElementBinders.put("Key", new a(this));
        this.childElementBinders.put(HttpHeaders.HEAD_KEY_LOCATION, new b(this));
        this.childElementBinders.put("Format", new c(this));
        this.childElementBinders.put("Width", new d(this));
        this.childElementBinders.put("Height", new e(this));
        this.childElementBinders.put("Size", new f(this));
        this.childElementBinders.put("Quality", new g(this));
        this.childElementBinders.put(HttpHeaders.HEAD_KEY_E_TAG, new h(this));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tencent.qcloud.qcloudxml.core.IXmlAdapter
    public PicObject fromXml(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        PicObject picObject = new PicObject();
        int eventType = xmlPullParser.getEventType();
        while (eventType != 1) {
            if (eventType == 2) {
                ChildElementBinder<PicObject> childElementBinder = this.childElementBinders.get(xmlPullParser.getName());
                if (childElementBinder != null) {
                    childElementBinder.fromXml(xmlPullParser, picObject);
                }
            } else if (eventType == 3 && "Object".equalsIgnoreCase(xmlPullParser.getName())) {
                return picObject;
            }
            eventType = xmlPullParser.next();
        }
        return picObject;
    }

    public void toXml(XmlSerializer xmlSerializer, PicObject picObject) throws IOException, XmlPullParserException {
        if (picObject != null) {
            xmlSerializer.startTag("", "Object");
            xmlSerializer.startTag("", "Key");
            xmlSerializer.text(String.valueOf(picObject.key));
            xmlSerializer.endTag("", "Key");
            xmlSerializer.startTag("", HttpHeaders.HEAD_KEY_LOCATION);
            xmlSerializer.text(String.valueOf(picObject.location));
            xmlSerializer.endTag("", HttpHeaders.HEAD_KEY_LOCATION);
            xmlSerializer.startTag("", "Format");
            xmlSerializer.text(String.valueOf(picObject.format));
            xmlSerializer.endTag("", "Format");
            xmlSerializer.startTag("", "Width");
            xmlSerializer.text(String.valueOf(picObject.width));
            xmlSerializer.endTag("", "Width");
            xmlSerializer.startTag("", "Height");
            xmlSerializer.text(String.valueOf(picObject.height));
            xmlSerializer.endTag("", "Height");
            xmlSerializer.startTag("", "Size");
            xmlSerializer.text(String.valueOf(picObject.size));
            xmlSerializer.endTag("", "Size");
            xmlSerializer.startTag("", "Quality");
            xmlSerializer.text(String.valueOf(picObject.quality));
            xmlSerializer.endTag("", "Quality");
            xmlSerializer.startTag("", HttpHeaders.HEAD_KEY_E_TAG);
            xmlSerializer.text(String.valueOf(picObject.etag));
            xmlSerializer.endTag("", HttpHeaders.HEAD_KEY_E_TAG);
            xmlSerializer.endTag("", "Object");
        }
    }
}
