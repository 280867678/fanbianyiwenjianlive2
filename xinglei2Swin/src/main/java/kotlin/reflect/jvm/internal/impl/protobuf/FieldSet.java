package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite.Builder;
import kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType;
import kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.JavaType;

final class FieldSet<FieldDescriptorType extends FieldDescriptorLite<FieldDescriptorType>> {
    private static final FieldSet DEFAULT_INSTANCE = new FieldSet(true);
    private final SmallSortedMap<FieldDescriptorType, Object> fields = SmallSortedMap.newFieldMap(16);
    private boolean hasLazyField = false;
    private boolean isImmutable;

    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.FieldSet$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType = new int[FieldType.values().length];
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$JavaType = new int[JavaType.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r0 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = r0;
            r0 = 1;
            r1 = $SwitchMap$com$google$protobuf$WireFormat$FieldType;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.DOUBLE;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = r2.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1[r2] = r0;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r1 = 2;
            r2 = $SwitchMap$com$google$protobuf$WireFormat$FieldType;	 Catch:{ NoSuchFieldError -> 0x001f }
            r3 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.FLOAT;	 Catch:{ NoSuchFieldError -> 0x001f }
            r3 = r3.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2[r3] = r1;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r2 = 3;
            r3 = $SwitchMap$com$google$protobuf$WireFormat$FieldType;	 Catch:{ NoSuchFieldError -> 0x002a }
            r4 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.INT64;	 Catch:{ NoSuchFieldError -> 0x002a }
            r4 = r4.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r3[r4] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r3 = 4;
            r4 = $SwitchMap$com$google$protobuf$WireFormat$FieldType;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r5 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.UINT64;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r5 = r5.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r4[r5] = r3;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r4 = 5;
            r5 = $SwitchMap$com$google$protobuf$WireFormat$FieldType;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r6 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.INT32;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r6 = r6.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r5[r6] = r4;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            r5 = 6;
            r6 = $SwitchMap$com$google$protobuf$WireFormat$FieldType;	 Catch:{ NoSuchFieldError -> 0x004b }
            r7 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.FIXED64;	 Catch:{ NoSuchFieldError -> 0x004b }
            r7 = r7.ordinal();	 Catch:{ NoSuchFieldError -> 0x004b }
            r6[r7] = r5;	 Catch:{ NoSuchFieldError -> 0x004b }
        L_0x004b:
            r6 = 7;
            r7 = $SwitchMap$com$google$protobuf$WireFormat$FieldType;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r8 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.FIXED32;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r8 = r8.ordinal();	 Catch:{ NoSuchFieldError -> 0x0056 }
            r7[r8] = r6;	 Catch:{ NoSuchFieldError -> 0x0056 }
        L_0x0056:
            r7 = 8;
            r8 = $SwitchMap$com$google$protobuf$WireFormat$FieldType;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r9 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.BOOL;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r9 = r9.ordinal();	 Catch:{ NoSuchFieldError -> 0x0062 }
            r8[r9] = r7;	 Catch:{ NoSuchFieldError -> 0x0062 }
        L_0x0062:
            r8 = 9;
            r9 = $SwitchMap$com$google$protobuf$WireFormat$FieldType;	 Catch:{ NoSuchFieldError -> 0x006e }
            r10 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.STRING;	 Catch:{ NoSuchFieldError -> 0x006e }
            r10 = r10.ordinal();	 Catch:{ NoSuchFieldError -> 0x006e }
            r9[r10] = r8;	 Catch:{ NoSuchFieldError -> 0x006e }
        L_0x006e:
            r9 = $SwitchMap$com$google$protobuf$WireFormat$FieldType;	 Catch:{ NoSuchFieldError -> 0x007a }
            r10 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.BYTES;	 Catch:{ NoSuchFieldError -> 0x007a }
            r10 = r10.ordinal();	 Catch:{ NoSuchFieldError -> 0x007a }
            r11 = 10;	 Catch:{ NoSuchFieldError -> 0x007a }
            r9[r10] = r11;	 Catch:{ NoSuchFieldError -> 0x007a }
        L_0x007a:
            r9 = $SwitchMap$com$google$protobuf$WireFormat$FieldType;	 Catch:{ NoSuchFieldError -> 0x0086 }
            r10 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.UINT32;	 Catch:{ NoSuchFieldError -> 0x0086 }
            r10 = r10.ordinal();	 Catch:{ NoSuchFieldError -> 0x0086 }
            r11 = 11;	 Catch:{ NoSuchFieldError -> 0x0086 }
            r9[r10] = r11;	 Catch:{ NoSuchFieldError -> 0x0086 }
        L_0x0086:
            r9 = $SwitchMap$com$google$protobuf$WireFormat$FieldType;	 Catch:{ NoSuchFieldError -> 0x0092 }
            r10 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.SFIXED32;	 Catch:{ NoSuchFieldError -> 0x0092 }
            r10 = r10.ordinal();	 Catch:{ NoSuchFieldError -> 0x0092 }
            r11 = 12;	 Catch:{ NoSuchFieldError -> 0x0092 }
            r9[r10] = r11;	 Catch:{ NoSuchFieldError -> 0x0092 }
        L_0x0092:
            r9 = $SwitchMap$com$google$protobuf$WireFormat$FieldType;	 Catch:{ NoSuchFieldError -> 0x009e }
            r10 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.SFIXED64;	 Catch:{ NoSuchFieldError -> 0x009e }
            r10 = r10.ordinal();	 Catch:{ NoSuchFieldError -> 0x009e }
            r11 = 13;	 Catch:{ NoSuchFieldError -> 0x009e }
            r9[r10] = r11;	 Catch:{ NoSuchFieldError -> 0x009e }
        L_0x009e:
            r9 = $SwitchMap$com$google$protobuf$WireFormat$FieldType;	 Catch:{ NoSuchFieldError -> 0x00aa }
            r10 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.SINT32;	 Catch:{ NoSuchFieldError -> 0x00aa }
            r10 = r10.ordinal();	 Catch:{ NoSuchFieldError -> 0x00aa }
            r11 = 14;	 Catch:{ NoSuchFieldError -> 0x00aa }
            r9[r10] = r11;	 Catch:{ NoSuchFieldError -> 0x00aa }
        L_0x00aa:
            r9 = $SwitchMap$com$google$protobuf$WireFormat$FieldType;	 Catch:{ NoSuchFieldError -> 0x00b6 }
            r10 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.SINT64;	 Catch:{ NoSuchFieldError -> 0x00b6 }
            r10 = r10.ordinal();	 Catch:{ NoSuchFieldError -> 0x00b6 }
            r11 = 15;	 Catch:{ NoSuchFieldError -> 0x00b6 }
            r9[r10] = r11;	 Catch:{ NoSuchFieldError -> 0x00b6 }
        L_0x00b6:
            r9 = $SwitchMap$com$google$protobuf$WireFormat$FieldType;	 Catch:{ NoSuchFieldError -> 0x00c2 }
            r10 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.GROUP;	 Catch:{ NoSuchFieldError -> 0x00c2 }
            r10 = r10.ordinal();	 Catch:{ NoSuchFieldError -> 0x00c2 }
            r11 = 16;	 Catch:{ NoSuchFieldError -> 0x00c2 }
            r9[r10] = r11;	 Catch:{ NoSuchFieldError -> 0x00c2 }
        L_0x00c2:
            r9 = $SwitchMap$com$google$protobuf$WireFormat$FieldType;	 Catch:{ NoSuchFieldError -> 0x00ce }
            r10 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.MESSAGE;	 Catch:{ NoSuchFieldError -> 0x00ce }
            r10 = r10.ordinal();	 Catch:{ NoSuchFieldError -> 0x00ce }
            r11 = 17;	 Catch:{ NoSuchFieldError -> 0x00ce }
            r9[r10] = r11;	 Catch:{ NoSuchFieldError -> 0x00ce }
        L_0x00ce:
            r9 = $SwitchMap$com$google$protobuf$WireFormat$FieldType;	 Catch:{ NoSuchFieldError -> 0x00da }
            r10 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType.ENUM;	 Catch:{ NoSuchFieldError -> 0x00da }
            r10 = r10.ordinal();	 Catch:{ NoSuchFieldError -> 0x00da }
            r11 = 18;	 Catch:{ NoSuchFieldError -> 0x00da }
            r9[r10] = r11;	 Catch:{ NoSuchFieldError -> 0x00da }
        L_0x00da:
            r9 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.JavaType.values();
            r9 = r9.length;
            r9 = new int[r9];
            $SwitchMap$com$google$protobuf$WireFormat$JavaType = r9;
            r9 = $SwitchMap$com$google$protobuf$WireFormat$JavaType;	 Catch:{ NoSuchFieldError -> 0x00ed }
            r10 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.JavaType.INT;	 Catch:{ NoSuchFieldError -> 0x00ed }
            r10 = r10.ordinal();	 Catch:{ NoSuchFieldError -> 0x00ed }
            r9[r10] = r0;	 Catch:{ NoSuchFieldError -> 0x00ed }
        L_0x00ed:
            r0 = $SwitchMap$com$google$protobuf$WireFormat$JavaType;	 Catch:{ NoSuchFieldError -> 0x00f7 }
            r9 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.JavaType.LONG;	 Catch:{ NoSuchFieldError -> 0x00f7 }
            r9 = r9.ordinal();	 Catch:{ NoSuchFieldError -> 0x00f7 }
            r0[r9] = r1;	 Catch:{ NoSuchFieldError -> 0x00f7 }
        L_0x00f7:
            r0 = $SwitchMap$com$google$protobuf$WireFormat$JavaType;	 Catch:{ NoSuchFieldError -> 0x0101 }
            r1 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.JavaType.FLOAT;	 Catch:{ NoSuchFieldError -> 0x0101 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0101 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0101 }
        L_0x0101:
            r0 = $SwitchMap$com$google$protobuf$WireFormat$JavaType;	 Catch:{ NoSuchFieldError -> 0x010b }
            r1 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.JavaType.DOUBLE;	 Catch:{ NoSuchFieldError -> 0x010b }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x010b }
            r0[r1] = r3;	 Catch:{ NoSuchFieldError -> 0x010b }
        L_0x010b:
            r0 = $SwitchMap$com$google$protobuf$WireFormat$JavaType;	 Catch:{ NoSuchFieldError -> 0x0115 }
            r1 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.JavaType.BOOLEAN;	 Catch:{ NoSuchFieldError -> 0x0115 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0115 }
            r0[r1] = r4;	 Catch:{ NoSuchFieldError -> 0x0115 }
        L_0x0115:
            r0 = $SwitchMap$com$google$protobuf$WireFormat$JavaType;	 Catch:{ NoSuchFieldError -> 0x011f }
            r1 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.JavaType.STRING;	 Catch:{ NoSuchFieldError -> 0x011f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x011f }
            r0[r1] = r5;	 Catch:{ NoSuchFieldError -> 0x011f }
        L_0x011f:
            r0 = $SwitchMap$com$google$protobuf$WireFormat$JavaType;	 Catch:{ NoSuchFieldError -> 0x0129 }
            r1 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.JavaType.BYTE_STRING;	 Catch:{ NoSuchFieldError -> 0x0129 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0129 }
            r0[r1] = r6;	 Catch:{ NoSuchFieldError -> 0x0129 }
        L_0x0129:
            r0 = $SwitchMap$com$google$protobuf$WireFormat$JavaType;	 Catch:{ NoSuchFieldError -> 0x0133 }
            r1 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.JavaType.ENUM;	 Catch:{ NoSuchFieldError -> 0x0133 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0133 }
            r0[r1] = r7;	 Catch:{ NoSuchFieldError -> 0x0133 }
        L_0x0133:
            r0 = $SwitchMap$com$google$protobuf$WireFormat$JavaType;	 Catch:{ NoSuchFieldError -> 0x013d }
            r1 = kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.JavaType.MESSAGE;	 Catch:{ NoSuchFieldError -> 0x013d }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x013d }
            r0[r1] = r8;	 Catch:{ NoSuchFieldError -> 0x013d }
        L_0x013d:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.1.<clinit>():void");
        }
    }

    public interface FieldDescriptorLite<T extends FieldDescriptorLite<T>> extends Comparable<T> {
        JavaType getLiteJavaType();

        FieldType getLiteType();

        int getNumber();

        Builder internalMergeFrom(Builder builder, MessageLite messageLite);

        boolean isPacked();

        boolean isRepeated();
    }

    private FieldSet() {
    }

    private FieldSet(boolean z) {
        makeImmutable();
    }

    public static <T extends FieldDescriptorLite<T>> FieldSet<T> newFieldSet() {
        return new FieldSet();
    }

    public static <T extends FieldDescriptorLite<T>> FieldSet<T> emptySet() {
        return DEFAULT_INSTANCE;
    }

    public void makeImmutable() {
        if (!this.isImmutable) {
            this.fields.makeImmutable();
            this.isImmutable = true;
        }
    }

    public FieldSet<FieldDescriptorType> clone() {
        FieldSet<FieldDescriptorType> newFieldSet = newFieldSet();
        for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
            Entry arrayEntryAt = this.fields.getArrayEntryAt(i);
            newFieldSet.setField((FieldDescriptorLite) arrayEntryAt.getKey(), arrayEntryAt.getValue());
        }
        for (Entry arrayEntryAt2 : this.fields.getOverflowEntries()) {
            newFieldSet.setField((FieldDescriptorLite) arrayEntryAt2.getKey(), arrayEntryAt2.getValue());
        }
        newFieldSet.hasLazyField = this.hasLazyField;
        return newFieldSet;
    }

    public Iterator<Entry<FieldDescriptorType, Object>> iterator() {
        if (this.hasLazyField) {
            return new LazyIterator(this.fields.entrySet().iterator());
        }
        return this.fields.entrySet().iterator();
    }

    public boolean hasField(FieldDescriptorType fieldDescriptorType) {
        if (!fieldDescriptorType.isRepeated()) {
            return this.fields.get(fieldDescriptorType) != null ? true : null;
        } else {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
    }

    public Object getField(FieldDescriptorType fieldDescriptorType) {
        fieldDescriptorType = this.fields.get(fieldDescriptorType);
        return fieldDescriptorType instanceof LazyField ? ((LazyField) fieldDescriptorType).getValue() : fieldDescriptorType;
    }

    public void setField(FieldDescriptorType fieldDescriptorType, Object obj) {
        if (!fieldDescriptorType.isRepeated()) {
            verifyType(fieldDescriptorType.getLiteType(), obj);
        } else if (obj instanceof List) {
            List<Object> arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            for (Object verifyType : arrayList) {
                verifyType(fieldDescriptorType.getLiteType(), verifyType);
            }
            obj = arrayList;
        } else {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        if (obj instanceof LazyField) {
            this.hasLazyField = true;
        }
        this.fields.put((Comparable) fieldDescriptorType, obj);
    }

    public int getRepeatedFieldCount(FieldDescriptorType fieldDescriptorType) {
        if (fieldDescriptorType.isRepeated()) {
            fieldDescriptorType = getField(fieldDescriptorType);
            if (fieldDescriptorType == null) {
                return null;
            }
            return ((List) fieldDescriptorType).size();
        }
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public Object getRepeatedField(FieldDescriptorType fieldDescriptorType, int i) {
        if (fieldDescriptorType.isRepeated()) {
            fieldDescriptorType = getField(fieldDescriptorType);
            if (fieldDescriptorType != null) {
                return ((List) fieldDescriptorType).get(i);
            }
            throw new IndexOutOfBoundsException();
        }
        throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
    }

    public void addRepeatedField(FieldDescriptorType fieldDescriptorType, Object obj) {
        if (fieldDescriptorType.isRepeated()) {
            List arrayList;
            verifyType(fieldDescriptorType.getLiteType(), obj);
            Object field = getField(fieldDescriptorType);
            if (field == null) {
                arrayList = new ArrayList();
                this.fields.put((Comparable) fieldDescriptorType, (Object) arrayList);
            } else {
                arrayList = (List) field;
            }
            arrayList.add(obj);
            return;
        }
        throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void verifyType(kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType r2, java.lang.Object r3) {
        /*
        if (r3 == 0) goto L_0x004c;
    L_0x0002:
        r0 = kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$JavaType;
        r2 = r2.getJavaType();
        r2 = r2.ordinal();
        r2 = r0[r2];
        r0 = 1;
        r1 = 0;
        switch(r2) {
            case 1: goto L_0x003f;
            case 2: goto L_0x003c;
            case 3: goto L_0x0039;
            case 4: goto L_0x0036;
            case 5: goto L_0x0033;
            case 6: goto L_0x0030;
            case 7: goto L_0x0027;
            case 8: goto L_0x001e;
            case 9: goto L_0x0014;
            default: goto L_0x0013;
        };
    L_0x0013:
        goto L_0x0041;
    L_0x0014:
        r2 = r3 instanceof kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
        if (r2 != 0) goto L_0x001c;
    L_0x0018:
        r2 = r3 instanceof kotlin.reflect.jvm.internal.impl.protobuf.LazyField;
        if (r2 == 0) goto L_0x0041;
    L_0x001c:
        r1 = 1;
        goto L_0x0041;
    L_0x001e:
        r2 = r3 instanceof java.lang.Integer;
        if (r2 != 0) goto L_0x001c;
    L_0x0022:
        r2 = r3 instanceof kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite;
        if (r2 == 0) goto L_0x0041;
    L_0x0026:
        goto L_0x001c;
    L_0x0027:
        r2 = r3 instanceof kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
        if (r2 != 0) goto L_0x001c;
    L_0x002b:
        r2 = r3 instanceof byte[];
        if (r2 == 0) goto L_0x0041;
    L_0x002f:
        goto L_0x001c;
    L_0x0030:
        r1 = r3 instanceof java.lang.String;
        goto L_0x0041;
    L_0x0033:
        r1 = r3 instanceof java.lang.Boolean;
        goto L_0x0041;
    L_0x0036:
        r1 = r3 instanceof java.lang.Double;
        goto L_0x0041;
    L_0x0039:
        r1 = r3 instanceof java.lang.Float;
        goto L_0x0041;
    L_0x003c:
        r1 = r3 instanceof java.lang.Long;
        goto L_0x0041;
    L_0x003f:
        r1 = r3 instanceof java.lang.Integer;
    L_0x0041:
        if (r1 == 0) goto L_0x0044;
    L_0x0043:
        return;
    L_0x0044:
        r2 = new java.lang.IllegalArgumentException;
        r3 = "Wrong object type used with protocol message reflection.";
        r2.<init>(r3);
        throw r2;
    L_0x004c:
        r2 = new java.lang.NullPointerException;
        r2.<init>();
        goto L_0x0053;
    L_0x0052:
        throw r2;
    L_0x0053:
        goto L_0x0052;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.verifyType(kotlin.reflect.jvm.internal.impl.protobuf.WireFormat$FieldType, java.lang.Object):void");
    }

    public boolean isInitialized() {
        for (int i = 0; i < this.fields.getNumArrayEntries(); i++) {
            if (!isInitialized(this.fields.getArrayEntryAt(i))) {
                return false;
            }
        }
        for (Entry isInitialized : this.fields.getOverflowEntries()) {
            if (!isInitialized(isInitialized)) {
                return false;
            }
        }
        return true;
    }

    private boolean isInitialized(Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorLite fieldDescriptorLite = (FieldDescriptorLite) entry.getKey();
        if (fieldDescriptorLite.getLiteJavaType() == JavaType.MESSAGE) {
            if (fieldDescriptorLite.isRepeated()) {
                for (MessageLite isInitialized : (List) entry.getValue()) {
                    if (!isInitialized.isInitialized()) {
                        return false;
                    }
                }
            }
            entry = entry.getValue();
            if (entry instanceof MessageLite) {
                if (((MessageLite) entry).isInitialized() == null) {
                    return false;
                }
            } else if ((entry instanceof LazyField) != null) {
                return true;
            } else {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
        }
        return true;
    }

    static int getWireFormatForFieldType(FieldType fieldType, boolean z) {
        return z ? 2 : fieldType.getWireType();
    }

    public void mergeFrom(FieldSet<FieldDescriptorType> fieldSet) {
        for (int i = 0; i < fieldSet.fields.getNumArrayEntries(); i++) {
            mergeFromField(fieldSet.fields.getArrayEntryAt(i));
        }
        for (FieldDescriptorType mergeFromField : fieldSet.fields.getOverflowEntries()) {
            mergeFromField(mergeFromField);
        }
    }

    private Object cloneIfMutable(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        Object obj2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, obj2, 0, bArr.length);
        return obj2;
    }

    private void mergeFromField(Entry<FieldDescriptorType, Object> entry) {
        Comparable comparable = (FieldDescriptorLite) entry.getKey();
        entry = entry.getValue();
        if (entry instanceof LazyField) {
            entry = ((LazyField) entry).getValue();
        }
        Object field;
        if (comparable.isRepeated()) {
            field = getField(comparable);
            if (field == null) {
                field = new ArrayList();
            }
            for (Object cloneIfMutable : (List) entry) {
                ((List) field).add(cloneIfMutable(cloneIfMutable));
            }
            this.fields.put(comparable, field);
        } else if (comparable.getLiteJavaType() == JavaType.MESSAGE) {
            field = getField(comparable);
            if (field == null) {
                this.fields.put(comparable, cloneIfMutable(entry));
                return;
            }
            this.fields.put(comparable, comparable.internalMergeFrom(((MessageLite) field).toBuilder(), (MessageLite) entry).build());
        } else {
            this.fields.put(comparable, cloneIfMutable(entry));
        }
    }

    public static Object readPrimitiveField(CodedInputStream codedInputStream, FieldType fieldType, boolean z) throws IOException {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
            case 1:
                return Double.valueOf(codedInputStream.readDouble());
            case 2:
                return Float.valueOf(codedInputStream.readFloat());
            case 3:
                return Long.valueOf(codedInputStream.readInt64());
            case 4:
                return Long.valueOf(codedInputStream.readUInt64());
            case 5:
                return Integer.valueOf(codedInputStream.readInt32());
            case 6:
                return Long.valueOf(codedInputStream.readFixed64());
            case 7:
                return Integer.valueOf(codedInputStream.readFixed32());
            case 8:
                return Boolean.valueOf(codedInputStream.readBool());
            case 9:
                if (z) {
                    return codedInputStream.readStringRequireUtf8();
                }
                return codedInputStream.readString();
            case 10:
                return codedInputStream.readBytes();
            case 11:
                return Integer.valueOf(codedInputStream.readUInt32());
            case 12:
                return Integer.valueOf(codedInputStream.readSFixed32());
            case 13:
                return Long.valueOf(codedInputStream.readSFixed64());
            case 14:
                return Integer.valueOf(codedInputStream.readSInt32());
            case 15:
                return Long.valueOf(codedInputStream.readSInt64());
            case 16:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 17:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 18:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    private static void writeElement(CodedOutputStream codedOutputStream, FieldType fieldType, int i, Object obj) throws IOException {
        if (fieldType == FieldType.GROUP) {
            codedOutputStream.writeGroup(i, (MessageLite) obj);
            return;
        }
        codedOutputStream.writeTag(i, getWireFormatForFieldType(fieldType, false));
        writeElementNoTag(codedOutputStream, fieldType, obj);
    }

    private static void writeElementNoTag(CodedOutputStream codedOutputStream, FieldType fieldType, Object obj) throws IOException {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
            case 1:
                codedOutputStream.writeDoubleNoTag(((Double) obj).doubleValue());
                return;
            case 2:
                codedOutputStream.writeFloatNoTag(((Float) obj).floatValue());
                return;
            case 3:
                codedOutputStream.writeInt64NoTag(((Long) obj).longValue());
                return;
            case 4:
                codedOutputStream.writeUInt64NoTag(((Long) obj).longValue());
                return;
            case 5:
                codedOutputStream.writeInt32NoTag(((Integer) obj).intValue());
                return;
            case 6:
                codedOutputStream.writeFixed64NoTag(((Long) obj).longValue());
                return;
            case 7:
                codedOutputStream.writeFixed32NoTag(((Integer) obj).intValue());
                return;
            case 8:
                codedOutputStream.writeBoolNoTag(((Boolean) obj).booleanValue());
                return;
            case 9:
                codedOutputStream.writeStringNoTag((String) obj);
                return;
            case 10:
                if ((obj instanceof ByteString) != null) {
                    codedOutputStream.writeBytesNoTag((ByteString) obj);
                    return;
                } else {
                    codedOutputStream.writeByteArrayNoTag((byte[]) obj);
                    return;
                }
            case 11:
                codedOutputStream.writeUInt32NoTag(((Integer) obj).intValue());
                return;
            case 12:
                codedOutputStream.writeSFixed32NoTag(((Integer) obj).intValue());
                return;
            case 13:
                codedOutputStream.writeSFixed64NoTag(((Long) obj).longValue());
                return;
            case 14:
                codedOutputStream.writeSInt32NoTag(((Integer) obj).intValue());
                return;
            case 15:
                codedOutputStream.writeSInt64NoTag(((Long) obj).longValue());
                return;
            case 16:
                codedOutputStream.writeGroupNoTag((MessageLite) obj);
                return;
            case 17:
                codedOutputStream.writeMessageNoTag((MessageLite) obj);
                return;
            case 18:
                if ((obj instanceof EnumLite) != null) {
                    codedOutputStream.writeEnumNoTag(((EnumLite) obj).getNumber());
                    return;
                } else {
                    codedOutputStream.writeEnumNoTag(((Integer) obj).intValue());
                    return;
                }
            default:
                return;
        }
    }

    public static void writeField(FieldDescriptorLite<?> fieldDescriptorLite, Object obj, CodedOutputStream codedOutputStream) throws IOException {
        FieldType liteType = fieldDescriptorLite.getLiteType();
        int number = fieldDescriptorLite.getNumber();
        if (fieldDescriptorLite.isRepeated()) {
            List<Object> list = (List) obj;
            if (fieldDescriptorLite.isPacked() != null) {
                codedOutputStream.writeTag(number, 2);
                fieldDescriptorLite = null;
                for (Object computeElementSizeNoTag : list) {
                    fieldDescriptorLite += computeElementSizeNoTag(liteType, computeElementSizeNoTag);
                }
                codedOutputStream.writeRawVarint32(fieldDescriptorLite);
                for (Object obj2 : list) {
                    writeElementNoTag(codedOutputStream, liteType, obj2);
                }
                return;
            }
            for (Object obj22 : list) {
                writeElement(codedOutputStream, liteType, number, obj22);
            }
        } else if ((obj22 instanceof LazyField) != null) {
            writeElement(codedOutputStream, liteType, number, ((LazyField) obj22).getValue());
        } else {
            writeElement(codedOutputStream, liteType, number, obj22);
        }
    }

    public int getSerializedSize() {
        int i = 0;
        for (int i2 = 0; i2 < this.fields.getNumArrayEntries(); i2++) {
            Entry arrayEntryAt = this.fields.getArrayEntryAt(i2);
            i += computeFieldSize((FieldDescriptorLite) arrayEntryAt.getKey(), arrayEntryAt.getValue());
        }
        for (Entry arrayEntryAt2 : this.fields.getOverflowEntries()) {
            i += computeFieldSize((FieldDescriptorLite) arrayEntryAt2.getKey(), arrayEntryAt2.getValue());
        }
        return i;
    }

    private static int computeElementSize(FieldType fieldType, int i, Object obj) {
        i = CodedOutputStream.computeTagSize(i);
        if (fieldType == FieldType.GROUP) {
            i *= 2;
        }
        return i + computeElementSizeNoTag(fieldType, obj);
    }

    private static int computeElementSizeNoTag(FieldType fieldType, Object obj) {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
            case 1:
                return CodedOutputStream.computeDoubleSizeNoTag(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.computeFloatSizeNoTag(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.computeInt64SizeNoTag(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.computeUInt64SizeNoTag(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.computeInt32SizeNoTag(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.computeFixed64SizeNoTag(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.computeFixed32SizeNoTag(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.computeBoolSizeNoTag(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.computeStringSizeNoTag((String) obj);
            case 10:
                if ((obj instanceof ByteString) != null) {
                    return CodedOutputStream.computeBytesSizeNoTag((ByteString) obj);
                }
                return CodedOutputStream.computeByteArraySizeNoTag((byte[]) obj);
            case 11:
                return CodedOutputStream.computeUInt32SizeNoTag(((Integer) obj).intValue());
            case 12:
                return CodedOutputStream.computeSFixed32SizeNoTag(((Integer) obj).intValue());
            case 13:
                return CodedOutputStream.computeSFixed64SizeNoTag(((Long) obj).longValue());
            case 14:
                return CodedOutputStream.computeSInt32SizeNoTag(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.computeSInt64SizeNoTag(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.computeGroupSizeNoTag((MessageLite) obj);
            case 17:
                if ((obj instanceof LazyField) != null) {
                    return CodedOutputStream.computeLazyFieldSizeNoTag((LazyField) obj);
                }
                return CodedOutputStream.computeMessageSizeNoTag((MessageLite) obj);
            case 18:
                if ((obj instanceof EnumLite) != null) {
                    return CodedOutputStream.computeEnumSizeNoTag(((EnumLite) obj).getNumber());
                }
                return CodedOutputStream.computeEnumSizeNoTag(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int computeFieldSize(FieldDescriptorLite<?> fieldDescriptorLite, Object obj) {
        FieldType liteType = fieldDescriptorLite.getLiteType();
        int number = fieldDescriptorLite.getNumber();
        if (!fieldDescriptorLite.isRepeated()) {
            return computeElementSize(liteType, number, obj);
        }
        int i = 0;
        if (fieldDescriptorLite.isPacked() != null) {
            for (Object obj2 : (List) obj2) {
                i += computeElementSizeNoTag(liteType, obj2);
            }
            return (CodedOutputStream.computeTagSize(number) + i) + CodedOutputStream.computeRawVarint32Size(i);
        }
        for (Object obj22 : (List) obj22) {
            i += computeElementSize(liteType, number, obj22);
        }
        return i;
    }
}
