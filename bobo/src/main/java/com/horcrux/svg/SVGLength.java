package com.horcrux.svg;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import com.navigationhybrid.navigator.Navigator;
import java.util.ArrayList;

/* access modifiers changed from: package-private */
public class SVGLength {
    final UnitType unit;
    final double value;

    public enum UnitType {
        UNKNOWN,
        NUMBER,
        PERCENTAGE,
        EMS,
        EXS,
        PX,
        CM,
        MM,
        IN,
        PT,
        PC
    }

    private SVGLength() {
        this.value = 0.0d;
        this.unit = UnitType.UNKNOWN;
    }

    SVGLength(double d) {
        this.value = d;
        this.unit = UnitType.NUMBER;
    }

    /* JADX WARNING: Removed duplicated region for block: B:51:0x00b8  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00c7  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00cc  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00db  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00e0  */
    private SVGLength(String str) {
        char c;
        String trim = str.trim();
        int length = trim.length();
        int i = length - 1;
        if (length == 0 || trim.equals(Navigator.MODE_NORMAL)) {
            this.unit = UnitType.UNKNOWN;
            this.value = 0.0d;
        } else if (trim.codePointAt(i) == 37) {
            this.unit = UnitType.PERCENTAGE;
            this.value = Double.valueOf(trim.substring(0, i)).doubleValue();
        } else {
            int i2 = length - 2;
            if (i2 > 0) {
                String substring = trim.substring(i2);
                int hashCode = substring.hashCode();
                if (hashCode != 3178) {
                    if (hashCode != 3240) {
                        if (hashCode != 3251) {
                            if (hashCode != 3365) {
                                if (hashCode != 3488) {
                                    if (hashCode != 3571) {
                                        if (hashCode != 3588) {
                                            if (hashCode == 3592 && substring.equals("px")) {
                                                c = 0;
                                                switch (c) {
                                                    case 0:
                                                        this.unit = UnitType.NUMBER;
                                                        length = i2;
                                                        break;
                                                    case 1:
                                                        this.unit = UnitType.EMS;
                                                        length = i2;
                                                        break;
                                                    case 2:
                                                        this.unit = UnitType.EXS;
                                                        length = i2;
                                                        break;
                                                    case 3:
                                                        this.unit = UnitType.PT;
                                                        length = i2;
                                                        break;
                                                    case 4:
                                                        this.unit = UnitType.PC;
                                                        length = i2;
                                                        break;
                                                    case 5:
                                                        this.unit = UnitType.MM;
                                                        length = i2;
                                                        break;
                                                    case 6:
                                                        this.unit = UnitType.CM;
                                                        length = i2;
                                                        break;
                                                    case 7:
                                                        this.unit = UnitType.IN;
                                                        length = i2;
                                                        break;
                                                    default:
                                                        this.unit = UnitType.NUMBER;
                                                        break;
                                                }
                                                this.value = Double.valueOf(trim.substring(0, length)).doubleValue();
                                                return;
                                            }
                                        } else if (substring.equals("pt")) {
                                            c = 3;
                                            switch (c) {
                                            }
                                            this.value = Double.valueOf(trim.substring(0, length)).doubleValue();
                                            return;
                                        }
                                    } else if (substring.equals("pc")) {
                                        c = 4;
                                        switch (c) {
                                        }
                                        this.value = Double.valueOf(trim.substring(0, length)).doubleValue();
                                        return;
                                    }
                                } else if (substring.equals("mm")) {
                                    c = 5;
                                    switch (c) {
                                    }
                                    this.value = Double.valueOf(trim.substring(0, length)).doubleValue();
                                    return;
                                }
                            } else if (substring.equals("in")) {
                                c = 7;
                                switch (c) {
                                }
                                this.value = Double.valueOf(trim.substring(0, length)).doubleValue();
                                return;
                            }
                        } else if (substring.equals("ex")) {
                            c = 2;
                            switch (c) {
                            }
                            this.value = Double.valueOf(trim.substring(0, length)).doubleValue();
                            return;
                        }
                    } else if (substring.equals("em")) {
                        c = 1;
                        switch (c) {
                        }
                        this.value = Double.valueOf(trim.substring(0, length)).doubleValue();
                        return;
                    }
                } else if (substring.equals("cm")) {
                    c = 6;
                    switch (c) {
                    }
                    this.value = Double.valueOf(trim.substring(0, length)).doubleValue();
                    return;
                }
                c = 65535;
                switch (c) {
                }
                this.value = Double.valueOf(trim.substring(0, length)).doubleValue();
                return;
            }
            this.unit = UnitType.NUMBER;
            this.value = Double.valueOf(trim).doubleValue();
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.horcrux.svg.SVGLength$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$facebook$react$bridge$ReadableType = new int[ReadableType.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|8) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0014 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001f */
        static {
            $SwitchMap$com$facebook$react$bridge$ReadableType[ReadableType.Number.ordinal()] = 1;
            $SwitchMap$com$facebook$react$bridge$ReadableType[ReadableType.String.ordinal()] = 2;
            try {
                $SwitchMap$com$facebook$react$bridge$ReadableType[ReadableType.Array.ordinal()] = 3;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    static SVGLength from(Dynamic dynamic) {
        int i = AnonymousClass1.$SwitchMap$com$facebook$react$bridge$ReadableType[dynamic.getType().ordinal()];
        if (i == 1) {
            return new SVGLength(dynamic.asDouble());
        }
        if (i != 2) {
            return new SVGLength();
        }
        return new SVGLength(dynamic.asString());
    }

    static String toString(Dynamic dynamic) {
        int i = AnonymousClass1.$SwitchMap$com$facebook$react$bridge$ReadableType[dynamic.getType().ordinal()];
        if (i == 1) {
            return String.valueOf(dynamic.asDouble());
        }
        if (i != 2) {
            return null;
        }
        return dynamic.asString();
    }

    static ArrayList<SVGLength> arrayFrom(Dynamic dynamic) {
        int i = AnonymousClass1.$SwitchMap$com$facebook$react$bridge$ReadableType[dynamic.getType().ordinal()];
        if (i == 1) {
            ArrayList<SVGLength> arrayList = new ArrayList<>(1);
            arrayList.add(new SVGLength(dynamic.asDouble()));
            return arrayList;
        } else if (i == 2) {
            ArrayList<SVGLength> arrayList2 = new ArrayList<>(1);
            arrayList2.add(new SVGLength(dynamic.asString()));
            return arrayList2;
        } else if (i != 3) {
            return null;
        } else {
            ReadableArray asArray = dynamic.asArray();
            int size = asArray.size();
            ArrayList<SVGLength> arrayList3 = new ArrayList<>(size);
            for (int i2 = 0; i2 < size; i2++) {
                arrayList3.add(from(asArray.getDynamic(i2)));
            }
            return arrayList3;
        }
    }
}
