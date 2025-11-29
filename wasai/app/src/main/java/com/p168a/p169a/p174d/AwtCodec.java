package com.p168a.p169a.p174d;

import com.huawei.hms.aaid.HmsInstanceIdEx;
import com.p168a.p169a.JSON;
import com.p168a.p169a.JSONException;
import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p172c.JSONLexer;
import com.p168a.p169a.p172c.ParseContext;
import com.p168a.p169a.p172c.p173a.ObjectDeserializer;
import java.awt.Color;
import java.awt.Font;
import java.awt.Point;
import java.awt.Rectangle;
import java.io.IOException;
import java.lang.reflect.Type;

/* renamed from: com.a.a.d.i */
/* loaded from: classes.dex */
public class AwtCodec implements ObjectDeserializer, ObjectSerializer {

    /* renamed from: a */
    public static final AwtCodec f7751a = new AwtCodec();

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: b_ */
    public int mo16970b_() {
        return 12;
    }

    /* renamed from: a */
    public static boolean m16987a(Class<?> cls) {
        return cls == Point.class || cls == Rectangle.class || cls == Font.class || cls == Color.class;
    }

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        SerializeWriter baVar = agVar.f7633b;
        if (obj == null) {
            baVar.m17007b();
            return;
        }
        if (obj instanceof Point) {
            Point point = (Point) obj;
            baVar.m17025a(m16988a(baVar, Point.class, '{'), "x", point.x);
            baVar.m17025a(',', "y", point.y);
        } else if (obj instanceof Font) {
            Font font = (Font) obj;
            baVar.m17023a(m16988a(baVar, Font.class, '{'), "name", font.getName());
            baVar.m17025a(',', "style", font.getStyle());
            baVar.m17025a(',', "size", font.getSize());
        } else if (obj instanceof Rectangle) {
            Rectangle rectangle = (Rectangle) obj;
            baVar.m17025a(m16988a(baVar, Rectangle.class, '{'), "x", rectangle.x);
            baVar.m17025a(',', "y", rectangle.y);
            baVar.m17025a(',', "width", rectangle.width);
            baVar.m17025a(',', "height", rectangle.height);
        } else if (obj instanceof Color) {
            Color color = (Color) obj;
            baVar.m17025a(m16988a(baVar, Color.class, '{'), "r", color.getRed());
            baVar.m17025a(',', "g", color.getGreen());
            baVar.m17025a(',', HmsInstanceIdEx.f15351a, color.getBlue());
            if (color.getAlpha() > 0) {
                baVar.m17025a(',', "alpha", color.getAlpha());
            }
        } else {
            throw new JSONException("not support awt class : " + obj.getClass().getName());
        }
        baVar.write(125);
    }

    /* renamed from: a */
    protected char m16988a(SerializeWriter baVar, Class<?> cls, char c) {
        if (!baVar.m17017a(SerializerFeature.WriteClassName)) {
            return c;
        }
        baVar.write(123);
        baVar.m17000c(JSON.f7382c);
        baVar.m17012a(cls.getName());
        return ',';
    }

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo16974a(DefaultJSONParser aVar, Type type, Object obj) {
        T t;
        JSONLexer cVar = aVar.f7456d;
        if (cVar.mo17222a() == 8) {
            cVar.mo17221a(16);
            return null;
        } else if (cVar.mo17222a() == 12 || cVar.mo17222a() == 16) {
            cVar.mo17205d();
            if (type == Point.class) {
                t = (T) m16989a(aVar, obj);
            } else if (type == Rectangle.class) {
                t = (T) m16984c(aVar);
            } else if (type == Color.class) {
                t = (T) m16986b(aVar);
            } else if (type == Font.class) {
                t = (T) m16990a(aVar);
            } else {
                throw new JSONException("not support awt class : " + type);
            }
            ParseContext g = aVar.m17316g();
            aVar.m17339a(t, obj);
            aVar.m17343a(g);
            return t;
        } else {
            throw new JSONException("syntax error");
        }
    }

    /* renamed from: a */
    protected Font m16990a(DefaultJSONParser aVar) {
        JSONLexer cVar = aVar.f7456d;
        int i = 0;
        String str = null;
        int i2 = 0;
        while (cVar.mo17222a() != 13) {
            if (cVar.mo17222a() == 4) {
                String l = cVar.mo17152l();
                cVar.mo17206c(2);
                if (l.equalsIgnoreCase("name")) {
                    if (cVar.mo17222a() == 4) {
                        str = cVar.mo17152l();
                        cVar.mo17205d();
                    } else {
                        throw new JSONException("syntax error");
                    }
                } else if (l.equalsIgnoreCase("style")) {
                    if (cVar.mo17222a() == 2) {
                        i = cVar.mo17187n();
                        cVar.mo17205d();
                    } else {
                        throw new JSONException("syntax error");
                    }
                } else if (!l.equalsIgnoreCase("size")) {
                    throw new JSONException("syntax error, " + l);
                } else if (cVar.mo17222a() == 2) {
                    i2 = cVar.mo17187n();
                    cVar.mo17205d();
                } else {
                    throw new JSONException("syntax error");
                }
                if (cVar.mo17222a() == 16) {
                    cVar.mo17221a(4);
                }
            } else {
                throw new JSONException("syntax error");
            }
        }
        cVar.mo17205d();
        return new Font(str, i, i2);
    }

    /* renamed from: b */
    protected Color m16986b(DefaultJSONParser aVar) {
        JSONLexer cVar = aVar.f7456d;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (cVar.mo17222a() != 13) {
            if (cVar.mo17222a() == 4) {
                String l = cVar.mo17152l();
                cVar.mo17206c(2);
                if (cVar.mo17222a() == 2) {
                    int n = cVar.mo17187n();
                    cVar.mo17205d();
                    if (l.equalsIgnoreCase("r")) {
                        i = n;
                    } else if (l.equalsIgnoreCase("g")) {
                        i2 = n;
                    } else if (l.equalsIgnoreCase(HmsInstanceIdEx.f15351a)) {
                        i3 = n;
                    } else if (l.equalsIgnoreCase("alpha")) {
                        i4 = n;
                    } else {
                        throw new JSONException("syntax error, " + l);
                    }
                    if (cVar.mo17222a() == 16) {
                        cVar.mo17221a(4);
                    }
                } else {
                    throw new JSONException("syntax error");
                }
            } else {
                throw new JSONException("syntax error");
            }
        }
        cVar.mo17205d();
        return new Color(i, i2, i3, i4);
    }

    /* renamed from: c */
    protected Rectangle m16984c(DefaultJSONParser aVar) {
        int i;
        JSONLexer cVar = aVar.f7456d;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (cVar.mo17222a() != 13) {
            if (cVar.mo17222a() == 4) {
                String l = cVar.mo17152l();
                cVar.mo17206c(2);
                int a = cVar.mo17222a();
                if (a == 2) {
                    i = cVar.mo17187n();
                    cVar.mo17205d();
                } else if (a == 3) {
                    i = (int) cVar.mo17183u();
                    cVar.mo17205d();
                } else {
                    throw new JSONException("syntax error");
                }
                if (l.equalsIgnoreCase("x")) {
                    i2 = i;
                } else if (l.equalsIgnoreCase("y")) {
                    i3 = i;
                } else if (l.equalsIgnoreCase("width")) {
                    i4 = i;
                } else if (l.equalsIgnoreCase("height")) {
                    i5 = i;
                } else {
                    throw new JSONException("syntax error, " + l);
                }
                if (cVar.mo17222a() == 16) {
                    cVar.mo17221a(4);
                }
            } else {
                throw new JSONException("syntax error");
            }
        }
        cVar.mo17205d();
        return new Rectangle(i2, i3, i4, i5);
    }

    /* renamed from: a */
    protected Point m16989a(DefaultJSONParser aVar, Object obj) {
        int i;
        JSONLexer cVar = aVar.f7456d;
        int i2 = 0;
        int i3 = 0;
        while (cVar.mo17222a() != 13) {
            if (cVar.mo17222a() == 4) {
                String l = cVar.mo17152l();
                if (JSON.f7382c.equals(l)) {
                    aVar.m17337a("java.awt.Point");
                } else if ("$ref".equals(l)) {
                    return (Point) m16985b(aVar, obj);
                } else {
                    cVar.mo17206c(2);
                    int a = cVar.mo17222a();
                    if (a == 2) {
                        i = cVar.mo17187n();
                        cVar.mo17205d();
                    } else if (a == 3) {
                        i = (int) cVar.mo17183u();
                        cVar.mo17205d();
                    } else {
                        throw new JSONException("syntax error : " + cVar.mo17212b());
                    }
                    if (l.equalsIgnoreCase("x")) {
                        i2 = i;
                    } else if (l.equalsIgnoreCase("y")) {
                        i3 = i;
                    } else {
                        throw new JSONException("syntax error, " + l);
                    }
                    if (cVar.mo17222a() == 16) {
                        cVar.mo17221a(4);
                    }
                }
            } else {
                throw new JSONException("syntax error");
            }
        }
        cVar.mo17205d();
        return new Point(i2, i3);
    }

    /* renamed from: b */
    private Object m16985b(DefaultJSONParser aVar, Object obj) {
        JSONLexer n = aVar.m17309n();
        n.mo17206c(4);
        String l = n.mo17152l();
        aVar.m17339a(aVar.m17316g(), obj);
        aVar.m17346a(new DefaultJSONParser.C1720a(aVar.m17316g(), l));
        aVar.m17311l();
        aVar.m17347a(1);
        n.mo17221a(13);
        aVar.m17327b(13);
        return null;
    }
}
