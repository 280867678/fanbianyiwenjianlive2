package com.p168a.p169a.p172c.p173a;

import com.p168a.p169a.JSON;
import com.p168a.p169a.p172c.DefaultJSONParser;
import com.p168a.p169a.p172c.JSONLexer;
import com.p168a.p169a.p174d.BeanContext;
import com.p168a.p169a.p174d.ContextObjectSerializer;
import com.p168a.p169a.p174d.JSONSerializer;
import com.p168a.p169a.p174d.ObjectSerializer;
import com.p168a.p169a.p174d.SerializeWriter;
import com.p168a.p169a.p174d.SerializerFeature;
import java.io.IOException;
import java.lang.reflect.Type;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.Locale;

/* renamed from: com.a.a.c.a.p */
/* loaded from: classes.dex */
public class Jdk8DateCodec extends ContextObjectDeserializer implements ObjectDeserializer, ObjectSerializer, ContextObjectSerializer {

    /* renamed from: a */
    public static final Jdk8DateCodec f7500a = new Jdk8DateCodec();

    /* renamed from: b */
    private static final DateTimeFormatter f7501b = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /* renamed from: c */
    private static final DateTimeFormatter f7502c = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");

    /* renamed from: d */
    private static final DateTimeFormatter f7503d = DateTimeFormatter.ofPattern("yyyy年M月d日 HH:mm:ss");

    /* renamed from: e */
    private static final DateTimeFormatter f7504e = DateTimeFormatter.ofPattern("yyyy年M月d日 H时m分s秒");

    /* renamed from: f */
    private static final DateTimeFormatter f7505f = DateTimeFormatter.ofPattern("yyyy년M월d일 HH:mm:ss");

    /* renamed from: g */
    private static final DateTimeFormatter f7506g = DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss");

    /* renamed from: h */
    private static final DateTimeFormatter f7507h = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    /* renamed from: i */
    private static final DateTimeFormatter f7508i = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

    /* renamed from: j */
    private static final DateTimeFormatter f7509j = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    /* renamed from: k */
    private static final DateTimeFormatter f7510k = DateTimeFormatter.ofPattern("yyyyMMdd");

    /* renamed from: l */
    private static final DateTimeFormatter f7511l = DateTimeFormatter.ofPattern("yyyy/MM/dd");

    /* renamed from: m */
    private static final DateTimeFormatter f7512m = DateTimeFormatter.ofPattern("yyyy年M月d日");

    /* renamed from: n */
    private static final DateTimeFormatter f7513n = DateTimeFormatter.ofPattern("yyyy년M월d일");

    /* renamed from: o */
    private static final DateTimeFormatter f7514o = DateTimeFormatter.ofPattern("MM/dd/yyyy");

    /* renamed from: p */
    private static final DateTimeFormatter f7515p = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    /* renamed from: q */
    private static final DateTimeFormatter f7516q = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    /* renamed from: r */
    private static final DateTimeFormatter f7517r = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    /* renamed from: s */
    private static final DateTimeFormatter f7518s = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").withZone(ZoneId.systemDefault());

    /* renamed from: t */
    private static final DateTimeFormatter f7519t = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: b_ */
    public int mo16970b_() {
        return 4;
    }

    @Override // com.p168a.p169a.p172c.p173a.ContextObjectDeserializer
    /* renamed from: a */
    public <T> T mo17246a(DefaultJSONParser aVar, Type type, Object obj, String str, int i) {
        DateTimeFormatter dateTimeFormatter;
        JSONLexer cVar = aVar.f7456d;
        if (cVar.mo17222a() == 8) {
            cVar.mo17205d();
            return null;
        } else if (cVar.mo17222a() == 4) {
            String l = cVar.mo17152l();
            cVar.mo17205d();
            if (str == null) {
                dateTimeFormatter = null;
            } else if ("yyyy-MM-dd HH:mm:ss".equals(str)) {
                dateTimeFormatter = f7501b;
            } else {
                dateTimeFormatter = DateTimeFormatter.ofPattern(str);
            }
            if ("".equals(l)) {
                return null;
            }
            if (type == LocalDateTime.class) {
                if (l.length() == 10 || l.length() == 8) {
                    return (T) LocalDateTime.of(m17244a(l, str, dateTimeFormatter), LocalTime.MIN);
                }
                return (T) m17243a(l, dateTimeFormatter);
            } else if (type == LocalDate.class) {
                if (l.length() != 23) {
                    return (T) m17244a(l, str, dateTimeFormatter);
                }
                LocalDateTime parse = LocalDateTime.parse(l);
                return (T) LocalDate.of(parse.getYear(), parse.getMonthValue(), parse.getDayOfMonth());
            } else if (type == LocalTime.class) {
                if (l.length() != 23) {
                    return (T) LocalTime.parse(l);
                }
                LocalDateTime parse2 = LocalDateTime.parse(l);
                return (T) LocalTime.of(parse2.getHour(), parse2.getMinute(), parse2.getSecond(), parse2.getNano());
            } else if (type == ZonedDateTime.class) {
                if (dateTimeFormatter == f7501b) {
                    dateTimeFormatter = f7518s;
                }
                return (T) m17242b(l, dateTimeFormatter);
            } else if (type == OffsetDateTime.class) {
                return (T) OffsetDateTime.parse(l);
            } else {
                if (type == OffsetTime.class) {
                    return (T) OffsetTime.parse(l);
                }
                if (type == ZoneId.class) {
                    return (T) ZoneId.of(l);
                }
                if (type == Period.class) {
                    return (T) Period.parse(l);
                }
                if (type == Duration.class) {
                    return (T) Duration.parse(l);
                }
                if (type == Instant.class) {
                    return (T) Instant.parse(l);
                }
                return null;
            }
        } else {
            throw new UnsupportedOperationException();
        }
    }

    /* renamed from: a */
    protected LocalDateTime m17243a(String str, DateTimeFormatter dateTimeFormatter) {
        if (dateTimeFormatter == null) {
            if (str.length() == 19) {
                char charAt = str.charAt(4);
                char charAt2 = str.charAt(7);
                char charAt3 = str.charAt(10);
                char charAt4 = str.charAt(13);
                char charAt5 = str.charAt(16);
                if (charAt4 == ':' && charAt5 == ':') {
                    if (charAt == '-' && charAt2 == '-') {
                        if (charAt3 == 'T') {
                            dateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
                        } else if (charAt3 == ' ') {
                            dateTimeFormatter = f7501b;
                        }
                    } else if (charAt == '-' && charAt2 == '-') {
                        dateTimeFormatter = f7501b;
                    } else if (charAt == '/' && charAt2 == '/') {
                        dateTimeFormatter = f7502c;
                    } else {
                        char charAt6 = str.charAt(0);
                        char charAt7 = str.charAt(1);
                        char charAt8 = str.charAt(2);
                        char charAt9 = str.charAt(3);
                        char charAt10 = str.charAt(5);
                        if (charAt8 == '/' && charAt10 == '/') {
                            int i = ((charAt9 - '0') * 10) + (charAt - '0');
                            if (((charAt6 - '0') * 10) + (charAt7 - '0') > 12) {
                                dateTimeFormatter = f7507h;
                            } else if (i > 12) {
                                dateTimeFormatter = f7506g;
                            } else {
                                String country = Locale.getDefault().getCountry();
                                if (country.equals("US")) {
                                    dateTimeFormatter = f7506g;
                                } else if (country.equals("BR") || country.equals("AU")) {
                                    dateTimeFormatter = f7507h;
                                }
                            }
                        } else if (charAt8 == '.' && charAt10 == '.') {
                            dateTimeFormatter = f7508i;
                        } else if (charAt8 == '-' && charAt10 == '-') {
                            dateTimeFormatter = f7509j;
                        }
                    }
                }
            }
            if (str.length() >= 17) {
                char charAt11 = str.charAt(4);
                if (charAt11 == 24180) {
                    if (str.charAt(str.length() - 1) == 31186) {
                        dateTimeFormatter = f7504e;
                    } else {
                        dateTimeFormatter = f7503d;
                    }
                } else if (charAt11 == 45380) {
                    dateTimeFormatter = f7505f;
                }
            }
        }
        if (dateTimeFormatter == null) {
            return LocalDateTime.parse(str);
        }
        return LocalDateTime.parse(str, dateTimeFormatter);
    }

    /* renamed from: a */
    protected LocalDate m17244a(String str, String str2, DateTimeFormatter dateTimeFormatter) {
        if (dateTimeFormatter == null) {
            if (str.length() == 8) {
                dateTimeFormatter = f7510k;
            }
            if (str.length() == 10) {
                char charAt = str.charAt(4);
                char charAt2 = str.charAt(7);
                if (charAt == '/' && charAt2 == '/') {
                    dateTimeFormatter = f7511l;
                }
                char charAt3 = str.charAt(0);
                char charAt4 = str.charAt(1);
                char charAt5 = str.charAt(2);
                char charAt6 = str.charAt(3);
                char charAt7 = str.charAt(5);
                if (charAt5 == '/' && charAt7 == '/') {
                    int i = ((charAt6 - '0') * 10) + (charAt - '0');
                    if (((charAt3 - '0') * 10) + (charAt4 - '0') > 12) {
                        dateTimeFormatter = f7515p;
                    } else if (i > 12) {
                        dateTimeFormatter = f7514o;
                    } else {
                        String country = Locale.getDefault().getCountry();
                        if (country.equals("US")) {
                            dateTimeFormatter = f7514o;
                        } else if (country.equals("BR") || country.equals("AU")) {
                            dateTimeFormatter = f7515p;
                        }
                    }
                } else if (charAt5 == '.' && charAt7 == '.') {
                    dateTimeFormatter = f7516q;
                } else if (charAt5 == '-' && charAt7 == '-') {
                    dateTimeFormatter = f7517r;
                }
            }
            if (str.length() >= 9) {
                char charAt8 = str.charAt(4);
                if (charAt8 == 24180) {
                    dateTimeFormatter = f7512m;
                } else if (charAt8 == 45380) {
                    dateTimeFormatter = f7513n;
                }
            }
        }
        if (dateTimeFormatter == null) {
            return LocalDate.parse(str);
        }
        return LocalDate.parse(str, dateTimeFormatter);
    }

    /* renamed from: b */
    protected ZonedDateTime m17242b(String str, DateTimeFormatter dateTimeFormatter) {
        if (dateTimeFormatter == null) {
            if (str.length() == 19) {
                char charAt = str.charAt(4);
                char charAt2 = str.charAt(7);
                char charAt3 = str.charAt(10);
                char charAt4 = str.charAt(13);
                char charAt5 = str.charAt(16);
                if (charAt4 == ':' && charAt5 == ':') {
                    if (charAt == '-' && charAt2 == '-') {
                        if (charAt3 == 'T') {
                            dateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
                        } else if (charAt3 == ' ') {
                            dateTimeFormatter = f7501b;
                        }
                    } else if (charAt == '-' && charAt2 == '-') {
                        dateTimeFormatter = f7501b;
                    } else if (charAt == '/' && charAt2 == '/') {
                        dateTimeFormatter = f7502c;
                    } else {
                        char charAt6 = str.charAt(0);
                        char charAt7 = str.charAt(1);
                        char charAt8 = str.charAt(2);
                        char charAt9 = str.charAt(3);
                        char charAt10 = str.charAt(5);
                        if (charAt8 == '/' && charAt10 == '/') {
                            int i = ((charAt9 - '0') * 10) + (charAt - '0');
                            if (((charAt6 - '0') * 10) + (charAt7 - '0') > 12) {
                                dateTimeFormatter = f7507h;
                            } else if (i > 12) {
                                dateTimeFormatter = f7506g;
                            } else {
                                String country = Locale.getDefault().getCountry();
                                if (country.equals("US")) {
                                    dateTimeFormatter = f7506g;
                                } else if (country.equals("BR") || country.equals("AU")) {
                                    dateTimeFormatter = f7507h;
                                }
                            }
                        } else if (charAt8 == '.' && charAt10 == '.') {
                            dateTimeFormatter = f7508i;
                        } else if (charAt8 == '-' && charAt10 == '-') {
                            dateTimeFormatter = f7509j;
                        }
                    }
                }
            }
            if (str.length() >= 17) {
                char charAt11 = str.charAt(4);
                if (charAt11 == 24180) {
                    if (str.charAt(str.length() - 1) == 31186) {
                        dateTimeFormatter = f7504e;
                    } else {
                        dateTimeFormatter = f7503d;
                    }
                } else if (charAt11 == 45380) {
                    dateTimeFormatter = f7505f;
                }
            }
        }
        if (dateTimeFormatter == null) {
            return ZonedDateTime.parse(str);
        }
        return ZonedDateTime.parse(str, dateTimeFormatter);
    }

    @Override // com.p168a.p169a.p174d.ObjectSerializer
    /* renamed from: a */
    public void mo16958a(JSONSerializer agVar, Object obj, Object obj2, Type type, int i) throws IOException {
        SerializeWriter baVar = agVar.f7633b;
        if (obj == null) {
            baVar.m17007b();
            return;
        }
        if (type == null) {
            type = obj.getClass();
        }
        if (type == LocalDateTime.class) {
            int a = SerializerFeature.UseISO8601DateFormat.m16998a();
            LocalDateTime localDateTime = (LocalDateTime) obj;
            String a2 = agVar.m17089a();
            if ((a2 == null && (a & i) != 0) || agVar.m17086a(SerializerFeature.UseISO8601DateFormat)) {
                a2 = "yyyy-MM-dd'T'HH:mm:ss";
            }
            if (localDateTime.getNano() == 0 || a2 != null) {
                if (a2 == null) {
                    a2 = JSON.f7384e;
                }
                m17245a(baVar, localDateTime, a2);
                return;
            }
            baVar.m17012a(obj.toString());
            return;
        }
        baVar.m17012a(obj.toString());
    }

    @Override // com.p168a.p169a.p174d.ContextObjectSerializer
    /* renamed from: a */
    public void mo16973a(JSONSerializer agVar, Object obj, BeanContext jVar) throws IOException {
        m17245a(agVar.f7633b, (TemporalAccessor) obj, jVar.m16981c());
    }

    /* renamed from: a */
    private void m17245a(SerializeWriter baVar, TemporalAccessor temporalAccessor, String str) {
        DateTimeFormatter dateTimeFormatter;
        if (str == "yyyy-MM-dd'T'HH:mm:ss") {
            dateTimeFormatter = f7519t;
        } else {
            dateTimeFormatter = DateTimeFormatter.ofPattern(str);
        }
        baVar.m17012a(dateTimeFormatter.format(temporalAccessor));
    }
}
