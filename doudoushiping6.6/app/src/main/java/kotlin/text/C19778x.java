package kotlin.text;

import com.google.android.exoplayer2.text.p214f.C6639b;
import com.one.cucumber.constants.C8903d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC19146af;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19199c;
import kotlin.AbstractC19741t;
import kotlin.C19159ao;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.collections.AbstractC19308t;
import kotlin.collections.C19273l;
import kotlin.collections.C19309u;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19517a;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.p505i.C19448k;
import kotlin.p505i.C19455o;
import kotlin.sequences.AbstractC19710m;
import kotlin.sequences.C19713p;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000|\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0019\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\u001a\u001c\u0010\t\u001a\u00020\n*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\r\u001a\u001c\u0010\u000e\u001a\u00020\n*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\r\u001a\u001f\u0010\u000f\u001a\u00020\r*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\f\u001a\u00020\rH\u0086\u0002\u001a\u001f\u0010\u000f\u001a\u00020\r*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\rH\u0086\u0002\u001a\u0015\u0010\u000f\u001a\u00020\r*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0087\n\u001a\u001c\u0010\u0014\u001a\u00020\r*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\f\u001a\u00020\r\u001a\u001c\u0010\u0014\u001a\u00020\r*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\r\u001a:\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0018\u00010\u0017*\u00020\u00022\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\r\u001aE\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0018\u00010\u0017*\u00020\u00022\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00192\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0002\b\u001c\u001a:\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0018\u00010\u0017*\u00020\u00022\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\r\u001a\u0012\u0010\u001e\u001a\u00020\r*\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u0006\u001a4\u0010 \u001a\u0002H!\"\f\b\u0000\u0010\"*\u00020\u0002*\u0002H!\"\u0004\b\u0001\u0010!*\u0002H\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u0002H!0$H\u0087\b¢\u0006\u0002\u0010%\u001a4\u0010&\u001a\u0002H!\"\f\b\u0000\u0010\"*\u00020\u0002*\u0002H!\"\u0004\b\u0001\u0010!*\u0002H\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u0002H!0$H\u0087\b¢\u0006\u0002\u0010%\u001a&\u0010'\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\r\u001a;\u0010'\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0002\b)\u001a&\u0010'\u001a\u00020\u0006*\u00020\u00022\u0006\u0010*\u001a\u00020\n2\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\r\u001a&\u0010+\u001a\u00020\u0006*\u00020\u00022\u0006\u0010,\u001a\u00020-2\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\r\u001a,\u0010+\u001a\u00020\u0006*\u00020\u00022\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\r\u001a\r\u0010.\u001a\u00020\r*\u00020\u0002H\u0087\b\u001a\r\u0010/\u001a\u00020\r*\u00020\u0002H\u0087\b\u001a\r\u00100\u001a\u00020\r*\u00020\u0002H\u0087\b\u001a \u00101\u001a\u00020\r*\u0004\u0018\u00010\u0002H\u0087\b\u0082\u0002\u000e\n\f\b\u0000\u0012\u0002\u0018\u0001\u001a\u0004\b\u0003\u0010\u0000\u001a \u00102\u001a\u00020\r*\u0004\u0018\u00010\u0002H\u0087\b\u0082\u0002\u000e\n\f\b\u0000\u0012\u0002\u0018\u0001\u001a\u0004\b\u0003\u0010\u0000\u001a\r\u00103\u001a\u000204*\u00020\u0002H\u0086\u0002\u001a&\u00105\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\r\u001a&\u00105\u001a\u00020\u0006*\u00020\u00022\u0006\u0010*\u001a\u00020\n2\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\r\u001a&\u00106\u001a\u00020\u0006*\u00020\u00022\u0006\u0010,\u001a\u00020-2\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\r\u001a,\u00106\u001a\u00020\u0006*\u00020\u00022\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\r\u001a\u0010\u00107\u001a\b\u0012\u0004\u0012\u00020\n08*\u00020\u0002\u001a\u0010\u00109\u001a\b\u0012\u0004\u0012\u00020\n0:*\u00020\u0002\u001a\u0015\u0010;\u001a\u00020\r*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0013H\u0087\f\u001a\u000f\u0010<\u001a\u00020\n*\u0004\u0018\u00010\nH\u0087\b\u001a\u001c\u0010=\u001a\u00020\u0002*\u00020\u00022\u0006\u0010>\u001a\u00020\u00062\b\b\u0002\u0010?\u001a\u00020\u0011\u001a\u001c\u0010=\u001a\u00020\n*\u00020\n2\u0006\u0010>\u001a\u00020\u00062\b\b\u0002\u0010?\u001a\u00020\u0011\u001a\u001c\u0010@\u001a\u00020\u0002*\u00020\u00022\u0006\u0010>\u001a\u00020\u00062\b\b\u0002\u0010?\u001a\u00020\u0011\u001a\u001c\u0010@\u001a\u00020\n*\u00020\n2\u0006\u0010>\u001a\u00020\u00062\b\b\u0002\u0010?\u001a\u00020\u0011\u001aG\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000108*\u00020\u00022\u000e\u0010B\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0C2\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010D\u001a\u00020\u0006H\u0002¢\u0006\u0004\bE\u0010F\u001a=\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000108*\u00020\u00022\u0006\u0010B\u001a\u00020-2\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010D\u001a\u00020\u0006H\u0002¢\u0006\u0002\bE\u001a4\u0010G\u001a\u00020\r*\u00020\u00022\u0006\u0010H\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010I\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\rH\u0000\u001a\u0012\u0010J\u001a\u00020\u0002*\u00020\u00022\u0006\u0010K\u001a\u00020\u0002\u001a\u0012\u0010J\u001a\u00020\n*\u00020\n2\u0006\u0010K\u001a\u00020\u0002\u001a\u001a\u0010L\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006\u001a\u0012\u0010L\u001a\u00020\u0002*\u00020\u00022\u0006\u0010M\u001a\u00020\u0001\u001a\u001d\u0010L\u001a\u00020\n*\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u0006H\u0087\b\u001a\u0015\u0010L\u001a\u00020\n*\u00020\n2\u0006\u0010M\u001a\u00020\u0001H\u0087\b\u001a\u0012\u0010N\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002\u001a\u0012\u0010N\u001a\u00020\n*\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0002\u001a\u0012\u0010O\u001a\u00020\u0002*\u00020\u00022\u0006\u0010P\u001a\u00020\u0002\u001a\u001a\u0010O\u001a\u00020\u0002*\u00020\u00022\u0006\u0010K\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002\u001a\u0012\u0010O\u001a\u00020\n*\u00020\n2\u0006\u0010P\u001a\u00020\u0002\u001a\u001a\u0010O\u001a\u00020\n*\u00020\n2\u0006\u0010K\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002\u001a+\u0010Q\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00132\u0014\b\b\u0010R\u001a\u000e\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020\u00020SH\u0087\b\u001a\u001d\u0010Q\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010U\u001a\u00020\nH\u0087\b\u001a$\u0010V\u001a\u00020\n*\u00020\n2\u0006\u0010P\u001a\u00020\u00112\u0006\u0010U\u001a\u00020\n2\b\b\u0002\u0010W\u001a\u00020\n\u001a$\u0010V\u001a\u00020\n*\u00020\n2\u0006\u0010P\u001a\u00020\n2\u0006\u0010U\u001a\u00020\n2\b\b\u0002\u0010W\u001a\u00020\n\u001a$\u0010X\u001a\u00020\n*\u00020\n2\u0006\u0010P\u001a\u00020\u00112\u0006\u0010U\u001a\u00020\n2\b\b\u0002\u0010W\u001a\u00020\n\u001a$\u0010X\u001a\u00020\n*\u00020\n2\u0006\u0010P\u001a\u00020\n2\u0006\u0010U\u001a\u00020\n2\b\b\u0002\u0010W\u001a\u00020\n\u001a$\u0010Y\u001a\u00020\n*\u00020\n2\u0006\u0010P\u001a\u00020\u00112\u0006\u0010U\u001a\u00020\n2\b\b\u0002\u0010W\u001a\u00020\n\u001a$\u0010Y\u001a\u00020\n*\u00020\n2\u0006\u0010P\u001a\u00020\n2\u0006\u0010U\u001a\u00020\n2\b\b\u0002\u0010W\u001a\u00020\n\u001a$\u0010Z\u001a\u00020\n*\u00020\n2\u0006\u0010P\u001a\u00020\u00112\u0006\u0010U\u001a\u00020\n2\b\b\u0002\u0010W\u001a\u00020\n\u001a$\u0010Z\u001a\u00020\n*\u00020\n2\u0006\u0010P\u001a\u00020\n2\u0006\u0010U\u001a\u00020\n2\b\b\u0002\u0010W\u001a\u00020\n\u001a\u001d\u0010[\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010U\u001a\u00020\nH\u0087\b\u001a\"\u0010\\\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00062\u0006\u0010U\u001a\u00020\u0002\u001a\u001a\u0010\\\u001a\u00020\u0002*\u00020\u00022\u0006\u0010M\u001a\u00020\u00012\u0006\u0010U\u001a\u00020\u0002\u001a%\u0010\\\u001a\u00020\n*\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00062\u0006\u0010U\u001a\u00020\u0002H\u0087\b\u001a\u001d\u0010\\\u001a\u00020\n*\u00020\n2\u0006\u0010M\u001a\u00020\u00012\u0006\u0010U\u001a\u00020\u0002H\u0087\b\u001a=\u0010]\u001a\b\u0012\u0004\u0012\u00020\n0:*\u00020\u00022\u0012\u0010B\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0C\"\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010D\u001a\u00020\u0006¢\u0006\u0002\u0010^\u001a0\u0010]\u001a\b\u0012\u0004\u0012\u00020\n0:*\u00020\u00022\n\u0010B\u001a\u00020-\"\u00020\u00112\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010D\u001a\u00020\u0006\u001a/\u0010]\u001a\b\u0012\u0004\u0012\u00020\n0:*\u00020\u00022\u0006\u0010P\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010D\u001a\u00020\u0006H\u0002¢\u0006\u0002\b_\u001a%\u0010]\u001a\b\u0012\u0004\u0012\u00020\n0:*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010D\u001a\u00020\u0006H\u0087\b\u001a=\u0010`\u001a\b\u0012\u0004\u0012\u00020\n08*\u00020\u00022\u0012\u0010B\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0C\"\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010D\u001a\u00020\u0006¢\u0006\u0002\u0010a\u001a0\u0010`\u001a\b\u0012\u0004\u0012\u00020\n08*\u00020\u00022\n\u0010B\u001a\u00020-\"\u00020\u00112\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010D\u001a\u00020\u0006\u001a\u001c\u0010b\u001a\u00020\r*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\f\u001a\u00020\r\u001a\u001c\u0010b\u001a\u00020\r*\u00020\u00022\u0006\u0010K\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\r\u001a$\u0010b\u001a\u00020\r*\u00020\u00022\u0006\u0010K\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\r\u001a\u0012\u0010c\u001a\u00020\u0002*\u00020\u00022\u0006\u0010M\u001a\u00020\u0001\u001a\u001d\u0010c\u001a\u00020\u0002*\u00020\n2\u0006\u0010d\u001a\u00020\u00062\u0006\u0010e\u001a\u00020\u0006H\u0087\b\u001a\u001f\u0010f\u001a\u00020\n*\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010(\u001a\u00020\u0006H\u0087\b\u001a\u0012\u0010f\u001a\u00020\n*\u00020\u00022\u0006\u0010M\u001a\u00020\u0001\u001a\u0012\u0010f\u001a\u00020\n*\u00020\n2\u0006\u0010M\u001a\u00020\u0001\u001a\u001c\u0010g\u001a\u00020\n*\u00020\n2\u0006\u0010P\u001a\u00020\u00112\b\b\u0002\u0010W\u001a\u00020\n\u001a\u001c\u0010g\u001a\u00020\n*\u00020\n2\u0006\u0010P\u001a\u00020\n2\b\b\u0002\u0010W\u001a\u00020\n\u001a\u001c\u0010h\u001a\u00020\n*\u00020\n2\u0006\u0010P\u001a\u00020\u00112\b\b\u0002\u0010W\u001a\u00020\n\u001a\u001c\u0010h\u001a\u00020\n*\u00020\n2\u0006\u0010P\u001a\u00020\n2\b\b\u0002\u0010W\u001a\u00020\n\u001a\u001c\u0010i\u001a\u00020\n*\u00020\n2\u0006\u0010P\u001a\u00020\u00112\b\b\u0002\u0010W\u001a\u00020\n\u001a\u001c\u0010i\u001a\u00020\n*\u00020\n2\u0006\u0010P\u001a\u00020\n2\b\b\u0002\u0010W\u001a\u00020\n\u001a\u001c\u0010j\u001a\u00020\n*\u00020\n2\u0006\u0010P\u001a\u00020\u00112\b\b\u0002\u0010W\u001a\u00020\n\u001a\u001c\u0010j\u001a\u00020\n*\u00020\n2\u0006\u0010P\u001a\u00020\n2\b\b\u0002\u0010W\u001a\u00020\n\u001a\n\u0010k\u001a\u00020\u0002*\u00020\u0002\u001a!\u0010k\u001a\u00020\u0002*\u00020\u00022\u0012\u0010l\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r0SH\u0086\b\u001a\u0016\u0010k\u001a\u00020\u0002*\u00020\u00022\n\u0010,\u001a\u00020-\"\u00020\u0011\u001a\r\u0010k\u001a\u00020\n*\u00020\nH\u0087\b\u001a!\u0010k\u001a\u00020\n*\u00020\n2\u0012\u0010l\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r0SH\u0086\b\u001a\u0016\u0010k\u001a\u00020\n*\u00020\n2\n\u0010,\u001a\u00020-\"\u00020\u0011\u001a\n\u0010m\u001a\u00020\u0002*\u00020\u0002\u001a!\u0010m\u001a\u00020\u0002*\u00020\u00022\u0012\u0010l\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r0SH\u0086\b\u001a\u0016\u0010m\u001a\u00020\u0002*\u00020\u00022\n\u0010,\u001a\u00020-\"\u00020\u0011\u001a\r\u0010m\u001a\u00020\n*\u00020\nH\u0087\b\u001a!\u0010m\u001a\u00020\n*\u00020\n2\u0012\u0010l\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r0SH\u0086\b\u001a\u0016\u0010m\u001a\u00020\n*\u00020\n2\n\u0010,\u001a\u00020-\"\u00020\u0011\u001a\n\u0010n\u001a\u00020\u0002*\u00020\u0002\u001a!\u0010n\u001a\u00020\u0002*\u00020\u00022\u0012\u0010l\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r0SH\u0086\b\u001a\u0016\u0010n\u001a\u00020\u0002*\u00020\u00022\n\u0010,\u001a\u00020-\"\u00020\u0011\u001a\r\u0010n\u001a\u00020\n*\u00020\nH\u0087\b\u001a!\u0010n\u001a\u00020\n*\u00020\n2\u0012\u0010l\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r0SH\u0086\b\u001a\u0016\u0010n\u001a\u00020\n*\u00020\n2\n\u0010,\u001a\u00020-\"\u00020\u0011\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0005\u001a\u00020\u0006*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006o"}, m10020e = {"indices", "Lkotlin/ranges/IntRange;", "", "getIndices", "(Ljava/lang/CharSequence;)Lkotlin/ranges/IntRange;", "lastIndex", "", "getLastIndex", "(Ljava/lang/CharSequence;)I", "commonPrefixWith", "", "other", "ignoreCase", "", "commonSuffixWith", "contains", "char", "", "regex", "Lkotlin/text/Regex;", "endsWith", "suffix", "findAnyOf", "Lkotlin/Pair;", "strings", "", "startIndex", "last", "findAnyOf$StringsKt__StringsKt", "findLastAnyOf", "hasSurrogatePairAt", C8903d.f28972f, "ifBlank", "R", "C", "defaultValue", "Lkotlin/Function0;", "(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "ifEmpty", "indexOf", "endIndex", "indexOf$StringsKt__StringsKt", "string", "indexOfAny", "chars", "", "isEmpty", "isNotBlank", "isNotEmpty", "isNullOrBlank", "isNullOrEmpty", "iterator", "Lkotlin/collections/CharIterator;", "lastIndexOf", "lastIndexOfAny", "lineSequence", "Lkotlin/sequences/Sequence;", "lines", "", "matches", "orEmpty", "padEnd", "length", "padChar", "padStart", "rangesDelimitedBy", "delimiters", "", "limit", "rangesDelimitedBy$StringsKt__StringsKt", "(Ljava/lang/CharSequence;[Ljava/lang/String;IZI)Lkotlin/sequences/Sequence;", "regionMatchesImpl", "thisOffset", "otherOffset", "removePrefix", "prefix", "removeRange", "range", "removeSuffix", "removeSurrounding", "delimiter", "replace", "transform", "Lkotlin/Function1;", "Lkotlin/text/MatchResult;", "replacement", "replaceAfter", "missingDelimiterValue", "replaceAfterLast", "replaceBefore", "replaceBeforeLast", "replaceFirst", "replaceRange", "split", "(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)Ljava/util/List;", "split$StringsKt__StringsKt", "splitToSequence", "(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)Lkotlin/sequences/Sequence;", "startsWith", "subSequence", C6639b.f21503L, C6639b.f21504M, "substring", "substringAfter", "substringAfterLast", "substringBefore", "substringBeforeLast", "trim", "predicate", "trimEnd", "trimStart", "kotlin-stdlib"}, m10019f = "kotlin/text/StringsKt", m10017h = 1)
/* renamed from: kotlin.text.x */
/* loaded from: classes3.dex */
public class C19778x extends C19777w {
    @AbstractC19477f
    /* renamed from: q */
    private static final String m9580q(@AbstractC21187e String str) {
        return str != null ? str : "";
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final CharSequence m9710a(@AbstractC21186d CharSequence trim, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(trim, "$this$trim");
        C19563ae.m10736f(predicate, "predicate");
        int length = trim.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean booleanValue = predicate.invoke(Character.valueOf(trim.charAt(!z ? i : length))).booleanValue();
            if (!z) {
                if (!booleanValue) {
                    z = true;
                } else {
                    i++;
                }
            } else if (!booleanValue) {
                break;
            } else {
                length--;
            }
        }
        return trim.subSequence(i, length + 1);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final String m9680a(@AbstractC21186d String trim, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(trim, "$this$trim");
        C19563ae.m10736f(predicate, "predicate");
        String str = trim;
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean booleanValue = predicate.invoke(Character.valueOf(str.charAt(!z ? i : length))).booleanValue();
            if (!z) {
                if (!booleanValue) {
                    z = true;
                } else {
                    i++;
                }
            } else if (!booleanValue) {
                break;
            } else {
                length--;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final CharSequence m9658b(@AbstractC21186d CharSequence trimStart, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(trimStart, "$this$trimStart");
        C19563ae.m10736f(predicate, "predicate");
        int length = trimStart.length();
        for (int i = 0; i < length; i++) {
            if (!predicate.invoke(Character.valueOf(trimStart.charAt(i))).booleanValue()) {
                return trimStart.subSequence(i, trimStart.length());
            }
        }
        return "";
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final String m9635b(@AbstractC21186d String trimStart, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        String str;
        C19563ae.m10736f(trimStart, "$this$trimStart");
        C19563ae.m10736f(predicate, "predicate");
        String str2 = trimStart;
        int length = str2.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            } else if (!predicate.invoke(Character.valueOf(str2.charAt(i))).booleanValue()) {
                str = str2.subSequence(i, str2.length());
                break;
            } else {
                i++;
            }
        }
        return str.toString();
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final CharSequence m9624c(@AbstractC21186d CharSequence trimEnd, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        C19563ae.m10736f(trimEnd, "$this$trimEnd");
        C19563ae.m10736f(predicate, "predicate");
        int length = trimEnd.length();
        do {
            length--;
            if (length < 0) {
                return "";
            }
        } while (predicate.invoke(Character.valueOf(trimEnd.charAt(length))).booleanValue());
        return trimEnd.subSequence(0, length + 1);
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final String m9612c(@AbstractC21186d String trimEnd, @AbstractC21186d AbstractC19518b<? super Character, Boolean> predicate) {
        String str;
        C19563ae.m10736f(trimEnd, "$this$trimEnd");
        C19563ae.m10736f(predicate, "predicate");
        String str2 = trimEnd;
        int length = str2.length();
        while (true) {
            length--;
            if (length >= 0) {
                if (!predicate.invoke(Character.valueOf(str2.charAt(length))).booleanValue()) {
                    str = str2.subSequence(0, length + 1);
                    break;
                }
            } else {
                break;
            }
        }
        return str.toString();
    }

    @AbstractC19477f
    /* renamed from: n */
    private static final String m9583n(@AbstractC21186d String str) {
        if (str != null) {
            return C19769o.m9678b((CharSequence) str).toString();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
    }

    @AbstractC19477f
    /* renamed from: o */
    private static final String m9582o(@AbstractC21186d String str) {
        if (str != null) {
            return C19769o.m9633c((CharSequence) str).toString();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
    }

    @AbstractC19477f
    /* renamed from: p */
    private static final String m9581p(@AbstractC21186d String str) {
        if (str != null) {
            return C19769o.m9610d((CharSequence) str).toString();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
    }

    /* renamed from: a */
    public static /* synthetic */ CharSequence m9731a(CharSequence charSequence, int i, char c, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            c = ' ';
        }
        return C19769o.m9732a(charSequence, i, c);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final CharSequence m9732a(@AbstractC21186d CharSequence padStart, int i, char c) {
        C19563ae.m10736f(padStart, "$this$padStart");
        if (i < 0) {
            throw new IllegalArgumentException("Desired length " + i + " is less than zero.");
        } else if (i <= padStart.length()) {
            return padStart.subSequence(0, padStart.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            int length = i - padStart.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append(c);
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            sb.append(padStart);
            return sb;
        }
    }

    /* renamed from: a */
    public static /* synthetic */ String m9688a(String str, int i, char c, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            c = ' ';
        }
        return C19769o.m9689a(str, i, c);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final String m9689a(@AbstractC21186d String padStart, int i, char c) {
        C19563ae.m10736f(padStart, "$this$padStart");
        return C19769o.m9732a((CharSequence) padStart, i, c).toString();
    }

    /* renamed from: b */
    public static /* synthetic */ CharSequence m9671b(CharSequence charSequence, int i, char c, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            c = ' ';
        }
        return C19769o.m9672b(charSequence, i, c);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final CharSequence m9672b(@AbstractC21186d CharSequence padEnd, int i, char c) {
        C19563ae.m10736f(padEnd, "$this$padEnd");
        if (i < 0) {
            throw new IllegalArgumentException("Desired length " + i + " is less than zero.");
        } else if (i <= padEnd.length()) {
            return padEnd.subSequence(0, padEnd.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            sb.append(padEnd);
            int length = i - padEnd.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append(c);
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            return sb;
        }
    }

    /* renamed from: b */
    public static /* synthetic */ String m9643b(String str, int i, char c, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            c = ' ';
        }
        return C19769o.m9644b(str, i, c);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final String m9644b(@AbstractC21186d String padEnd, int i, char c) {
        C19563ae.m10736f(padEnd, "$this$padEnd");
        return C19769o.m9672b((CharSequence) padEnd, i, c).toString();
    }

    @AbstractC19477f
    /* renamed from: j */
    private static final boolean m9588j(@AbstractC21187e CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    @AbstractC19477f
    /* renamed from: k */
    private static final boolean m9587k(@AbstractC21186d CharSequence charSequence) {
        return charSequence.length() == 0;
    }

    @AbstractC19477f
    /* renamed from: l */
    private static final boolean m9586l(@AbstractC21186d CharSequence charSequence) {
        return charSequence.length() > 0;
    }

    @AbstractC19477f
    /* renamed from: m */
    private static final boolean m9585m(@AbstractC21186d CharSequence charSequence) {
        return !C19769o.m9815a(charSequence);
    }

    @AbstractC19477f
    /* renamed from: n */
    private static final boolean m9584n(@AbstractC21187e CharSequence charSequence) {
        return charSequence == null || C19769o.m9815a(charSequence);
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\f\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\t\u0010\u0004\u001a\u00020\u0005H\u0096\u0002J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, m10020e = {"kotlin/text/StringsKt__StringsKt$iterator$1", "Lkotlin/collections/CharIterator;", C8903d.f28972f, "", "hasNext", "", "nextChar", "", "kotlin-stdlib"})
    /* renamed from: kotlin.text.x$a */
    /* loaded from: classes.dex */
    public static final class C19779a extends AbstractC19308t {

        /* renamed from: a */
        final /* synthetic */ CharSequence f60408a;

        /* renamed from: b */
        private int f60409b;

        C19779a(CharSequence charSequence) {
            this.f60408a = charSequence;
        }

        @Override // kotlin.collections.AbstractC19308t
        /* renamed from: b */
        public char mo9579b() {
            CharSequence charSequence = this.f60408a;
            int i = this.f60409b;
            this.f60409b = i + 1;
            return charSequence.charAt(i);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f60409b < this.f60408a.length();
        }
    }

    @AbstractC21186d
    /* renamed from: e */
    public static final AbstractC19308t m9597e(@AbstractC21186d CharSequence iterator) {
        C19563ae.m10736f(iterator, "$this$iterator");
        return new C19779a(iterator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: a */
    private static final <C extends CharSequence & R, R> R m9711a(C c, AbstractC19517a<? extends R> aVar) {
        return c.length() == 0 ? aVar.invoke() : c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: b */
    private static final <C extends CharSequence & R, R> R m9659b(C c, AbstractC19517a<? extends R> aVar) {
        return C19769o.m9815a(c) ? aVar.invoke() : c;
    }

    @AbstractC21186d
    /* renamed from: f */
    public static final C19448k m9592f(@AbstractC21186d CharSequence indices) {
        C19563ae.m10736f(indices, "$this$indices");
        return new C19448k(0, indices.length() - 1);
    }

    /* renamed from: g */
    public static final int m9591g(@AbstractC21186d CharSequence lastIndex) {
        C19563ae.m10736f(lastIndex, "$this$lastIndex");
        return lastIndex.length() - 1;
    }

    /* renamed from: b */
    public static final boolean m9673b(@AbstractC21186d CharSequence hasSurrogatePairAt, int i) {
        C19563ae.m10736f(hasSurrogatePairAt, "$this$hasSurrogatePairAt");
        return i >= 0 && hasSurrogatePairAt.length() + (-2) >= i && Character.isHighSurrogate(hasSurrogatePairAt.charAt(i)) && Character.isLowSurrogate(hasSurrogatePairAt.charAt(i + 1));
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final String m9682a(@AbstractC21186d String substring, @AbstractC21186d C19448k range) {
        C19563ae.m10736f(substring, "$this$substring");
        C19563ae.m10736f(range, "range");
        String substring2 = substring.substring(range.mo11033g().intValue(), range.mo11031i().intValue() + 1);
        C19563ae.m10749b(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring2;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final CharSequence m9713a(@AbstractC21186d CharSequence subSequence, @AbstractC21186d C19448k range) {
        C19563ae.m10736f(subSequence, "$this$subSequence");
        C19563ae.m10736f(range, "range");
        return subSequence.subSequence(range.mo11033g().intValue(), range.mo11031i().intValue() + 1);
    }

    @AbstractC19199c(m14071a = "Use parameters named startIndex and endIndex.", m14070b = @AbstractC19146af(m14500a = "subSequence(startIndex = start, endIndex = end)", m14499b = {}))
    @AbstractC19477f
    /* renamed from: b */
    private static final CharSequence m9642b(@AbstractC21186d String str, int i, int i2) {
        return str.subSequence(i, i2);
    }

    /* renamed from: a */
    static /* synthetic */ String m9729a(CharSequence charSequence, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = charSequence.length();
        }
        return charSequence.subSequence(i, i2).toString();
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final String m9670b(@AbstractC21186d CharSequence charSequence, int i, int i2) {
        return charSequence.subSequence(i, i2).toString();
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final String m9660b(@AbstractC21186d CharSequence substring, @AbstractC21186d C19448k range) {
        C19563ae.m10736f(substring, "$this$substring");
        C19563ae.m10736f(range, "range");
        return substring.subSequence(range.mo11033g().intValue(), range.mo11031i().intValue() + 1).toString();
    }

    /* renamed from: a */
    public static /* synthetic */ String m9692a(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return C19769o.m9693a(str, c, str2);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final String m9693a(@AbstractC21186d String substringBefore, char c, @AbstractC21186d String missingDelimiterValue) {
        C19563ae.m10736f(substringBefore, "$this$substringBefore");
        C19563ae.m10736f(missingDelimiterValue, "missingDelimiterValue");
        int a = C19769o.m9735a((CharSequence) substringBefore, c, 0, false, 6, (Object) null);
        if (a == -1) {
            return missingDelimiterValue;
        }
        String substring = substringBefore.substring(0, a);
        C19563ae.m10749b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: b */
    public static /* synthetic */ String m9639b(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return C19769o.m9640b(str, str2, str3);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final String m9640b(@AbstractC21186d String substringBefore, @AbstractC21186d String delimiter, @AbstractC21186d String missingDelimiterValue) {
        C19563ae.m10736f(substringBefore, "$this$substringBefore");
        C19563ae.m10736f(delimiter, "delimiter");
        C19563ae.m10736f(missingDelimiterValue, "missingDelimiterValue");
        int a = C19769o.m9718a((CharSequence) substringBefore, delimiter, 0, false, 6, (Object) null);
        if (a == -1) {
            return missingDelimiterValue;
        }
        String substring = substringBefore.substring(0, a);
        C19563ae.m10749b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: b */
    public static /* synthetic */ String m9647b(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return C19769o.m9648b(str, c, str2);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final String m9648b(@AbstractC21186d String substringAfter, char c, @AbstractC21186d String missingDelimiterValue) {
        C19563ae.m10736f(substringAfter, "$this$substringAfter");
        C19563ae.m10736f(missingDelimiterValue, "missingDelimiterValue");
        int a = C19769o.m9735a((CharSequence) substringAfter, c, 0, false, 6, (Object) null);
        if (a == -1) {
            return missingDelimiterValue;
        }
        String substring = substringAfter.substring(a + 1, substringAfter.length());
        C19563ae.m10749b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: c */
    public static /* synthetic */ String m9615c(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return C19769o.m9616c(str, str2, str3);
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final String m9616c(@AbstractC21186d String substringAfter, @AbstractC21186d String delimiter, @AbstractC21186d String missingDelimiterValue) {
        C19563ae.m10736f(substringAfter, "$this$substringAfter");
        C19563ae.m10736f(delimiter, "delimiter");
        C19563ae.m10736f(missingDelimiterValue, "missingDelimiterValue");
        int a = C19769o.m9718a((CharSequence) substringAfter, delimiter, 0, false, 6, (Object) null);
        if (a == -1) {
            return missingDelimiterValue;
        }
        String substring = substringAfter.substring(a + delimiter.length(), substringAfter.length());
        C19563ae.m10749b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: c */
    public static /* synthetic */ String m9621c(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return C19769o.m9622c(str, c, str2);
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final String m9622c(@AbstractC21186d String substringBeforeLast, char c, @AbstractC21186d String missingDelimiterValue) {
        C19563ae.m10736f(substringBeforeLast, "$this$substringBeforeLast");
        C19563ae.m10736f(missingDelimiterValue, "missingDelimiterValue");
        int b = C19769o.m9676b((CharSequence) substringBeforeLast, c, 0, false, 6, (Object) null);
        if (b == -1) {
            return missingDelimiterValue;
        }
        String substring = substringBeforeLast.substring(0, b);
        C19563ae.m10749b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: d */
    public static /* synthetic */ String m9600d(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return C19769o.m9601d(str, str2, str3);
    }

    @AbstractC21186d
    /* renamed from: d */
    public static final String m9601d(@AbstractC21186d String substringBeforeLast, @AbstractC21186d String delimiter, @AbstractC21186d String missingDelimiterValue) {
        C19563ae.m10736f(substringBeforeLast, "$this$substringBeforeLast");
        C19563ae.m10736f(delimiter, "delimiter");
        C19563ae.m10736f(missingDelimiterValue, "missingDelimiterValue");
        int b = C19769o.m9664b((CharSequence) substringBeforeLast, delimiter, 0, false, 6, (Object) null);
        if (b == -1) {
            return missingDelimiterValue;
        }
        String substring = substringBeforeLast.substring(0, b);
        C19563ae.m10749b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: d */
    public static /* synthetic */ String m9604d(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return C19769o.m9605d(str, c, str2);
    }

    @AbstractC21186d
    /* renamed from: d */
    public static final String m9605d(@AbstractC21186d String substringAfterLast, char c, @AbstractC21186d String missingDelimiterValue) {
        C19563ae.m10736f(substringAfterLast, "$this$substringAfterLast");
        C19563ae.m10736f(missingDelimiterValue, "missingDelimiterValue");
        int b = C19769o.m9676b((CharSequence) substringAfterLast, c, 0, false, 6, (Object) null);
        if (b == -1) {
            return missingDelimiterValue;
        }
        String substring = substringAfterLast.substring(b + 1, substringAfterLast.length());
        C19563ae.m10749b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    /* renamed from: e */
    public static /* synthetic */ String m9593e(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return C19769o.m9594e(str, str2, str3);
    }

    @AbstractC21186d
    /* renamed from: e */
    public static final String m9594e(@AbstractC21186d String substringAfterLast, @AbstractC21186d String delimiter, @AbstractC21186d String missingDelimiterValue) {
        C19563ae.m10736f(substringAfterLast, "$this$substringAfterLast");
        C19563ae.m10736f(delimiter, "delimiter");
        C19563ae.m10736f(missingDelimiterValue, "missingDelimiterValue");
        int b = C19769o.m9664b((CharSequence) substringAfterLast, delimiter, 0, false, 6, (Object) null);
        if (b == -1) {
            return missingDelimiterValue;
        }
        String substring = substringAfterLast.substring(b + delimiter.length(), substringAfterLast.length());
        C19563ae.m10749b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final CharSequence m9728a(@AbstractC21186d CharSequence replaceRange, int i, int i2, @AbstractC21186d CharSequence replacement) {
        C19563ae.m10736f(replaceRange, "$this$replaceRange");
        C19563ae.m10736f(replacement, "replacement");
        if (i2 >= i) {
            StringBuilder sb = new StringBuilder();
            sb.append(replaceRange, 0, i);
            sb.append(replacement);
            sb.append(replaceRange, i2, replaceRange.length());
            return sb;
        }
        throw new IndexOutOfBoundsException("End index (" + i2 + ") is less than start index (" + i + ").");
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final String m9687a(@AbstractC21186d String str, int i, int i2, CharSequence charSequence) {
        if (str != null) {
            return C19769o.m9728a((CharSequence) str, i, i2, charSequence).toString();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final CharSequence m9712a(@AbstractC21186d CharSequence replaceRange, @AbstractC21186d C19448k range, @AbstractC21186d CharSequence replacement) {
        C19563ae.m10736f(replaceRange, "$this$replaceRange");
        C19563ae.m10736f(range, "range");
        C19563ae.m10736f(replacement, "replacement");
        return C19769o.m9728a(replaceRange, range.mo11033g().intValue(), range.mo11031i().intValue() + 1, replacement);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final String m9681a(@AbstractC21186d String str, C19448k kVar, CharSequence charSequence) {
        if (str != null) {
            return C19769o.m9712a((CharSequence) str, kVar, charSequence).toString();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final CharSequence m9730a(@AbstractC21186d CharSequence removeRange, int i, int i2) {
        C19563ae.m10736f(removeRange, "$this$removeRange");
        if (i2 < i) {
            throw new IndexOutOfBoundsException("End index (" + i2 + ") is less than start index (" + i + ").");
        } else if (i2 == i) {
            return removeRange.subSequence(0, removeRange.length());
        } else {
            StringBuilder sb = new StringBuilder(removeRange.length() - (i2 - i));
            sb.append(removeRange, 0, i);
            sb.append(removeRange, i2, removeRange.length());
            return sb;
        }
    }

    @AbstractC19477f
    /* renamed from: c */
    private static final String m9618c(@AbstractC21186d String str, int i, int i2) {
        if (str != null) {
            return C19769o.m9730a((CharSequence) str, i, i2).toString();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final CharSequence m9625c(@AbstractC21186d CharSequence removeRange, @AbstractC21186d C19448k range) {
        C19563ae.m10736f(removeRange, "$this$removeRange");
        C19563ae.m10736f(range, "range");
        return C19769o.m9730a(removeRange, range.mo11033g().intValue(), range.mo11031i().intValue() + 1);
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final String m9636b(@AbstractC21186d String str, C19448k kVar) {
        if (str != null) {
            return C19769o.m9625c(str, kVar).toString();
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final CharSequence m9727a(@AbstractC21186d CharSequence removePrefix, @AbstractC21186d CharSequence prefix) {
        C19563ae.m10736f(removePrefix, "$this$removePrefix");
        C19563ae.m10736f(prefix, "prefix");
        if (C19769o.m9720a(removePrefix, prefix, false, 2, (Object) null)) {
            return removePrefix.subSequence(prefix.length(), removePrefix.length());
        }
        return removePrefix.subSequence(0, removePrefix.length());
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final String m9686a(@AbstractC21186d String removePrefix, @AbstractC21186d CharSequence prefix) {
        C19563ae.m10736f(removePrefix, "$this$removePrefix");
        C19563ae.m10736f(prefix, "prefix");
        if (!C19769o.m9720a((CharSequence) removePrefix, prefix, false, 2, (Object) null)) {
            return removePrefix;
        }
        String substring = removePrefix.substring(prefix.length());
        C19563ae.m10749b(substring, "(this as java.lang.String).substring(startIndex)");
        return substring;
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final CharSequence m9668b(@AbstractC21186d CharSequence removeSuffix, @AbstractC21186d CharSequence suffix) {
        C19563ae.m10736f(removeSuffix, "$this$removeSuffix");
        C19563ae.m10736f(suffix, "suffix");
        if (C19769o.m9666b(removeSuffix, suffix, false, 2, (Object) null)) {
            return removeSuffix.subSequence(0, removeSuffix.length() - suffix.length());
        }
        return removeSuffix.subSequence(0, removeSuffix.length());
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final String m9641b(@AbstractC21186d String removeSuffix, @AbstractC21186d CharSequence suffix) {
        C19563ae.m10736f(removeSuffix, "$this$removeSuffix");
        C19563ae.m10736f(suffix, "suffix");
        if (!C19769o.m9666b((CharSequence) removeSuffix, suffix, false, 2, (Object) null)) {
            return removeSuffix;
        }
        String substring = removeSuffix.substring(0, removeSuffix.length() - suffix.length());
        C19563ae.m10749b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final CharSequence m9722a(@AbstractC21186d CharSequence removeSurrounding, @AbstractC21186d CharSequence prefix, @AbstractC21186d CharSequence suffix) {
        C19563ae.m10736f(removeSurrounding, "$this$removeSurrounding");
        C19563ae.m10736f(prefix, "prefix");
        C19563ae.m10736f(suffix, "suffix");
        if (removeSurrounding.length() < prefix.length() + suffix.length() || !C19769o.m9720a(removeSurrounding, prefix, false, 2, (Object) null) || !C19769o.m9666b(removeSurrounding, suffix, false, 2, (Object) null)) {
            return removeSurrounding.subSequence(0, removeSurrounding.length());
        }
        return removeSurrounding.subSequence(prefix.length(), removeSurrounding.length() - suffix.length());
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final String m9685a(@AbstractC21186d String removeSurrounding, @AbstractC21186d CharSequence prefix, @AbstractC21186d CharSequence suffix) {
        C19563ae.m10736f(removeSurrounding, "$this$removeSurrounding");
        C19563ae.m10736f(prefix, "prefix");
        C19563ae.m10736f(suffix, "suffix");
        if (removeSurrounding.length() < prefix.length() + suffix.length()) {
            return removeSurrounding;
        }
        String str = removeSurrounding;
        if (!C19769o.m9720a((CharSequence) str, prefix, false, 2, (Object) null) || !C19769o.m9666b((CharSequence) str, suffix, false, 2, (Object) null)) {
            return removeSurrounding;
        }
        String substring = removeSurrounding.substring(prefix.length(), removeSurrounding.length() - suffix.length());
        C19563ae.m10749b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return substring;
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final CharSequence m9630c(@AbstractC21186d CharSequence removeSurrounding, @AbstractC21186d CharSequence delimiter) {
        C19563ae.m10736f(removeSurrounding, "$this$removeSurrounding");
        C19563ae.m10736f(delimiter, "delimiter");
        return C19769o.m9722a(removeSurrounding, delimiter, delimiter);
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final String m9617c(@AbstractC21186d String removeSurrounding, @AbstractC21186d CharSequence delimiter) {
        C19563ae.m10736f(removeSurrounding, "$this$removeSurrounding");
        C19563ae.m10736f(delimiter, "delimiter");
        return C19769o.m9685a(removeSurrounding, delimiter, delimiter);
    }

    /* renamed from: a */
    public static /* synthetic */ String m9690a(String str, char c, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = str;
        }
        return C19769o.m9691a(str, c, str2, str3);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final String m9691a(@AbstractC21186d String replaceBefore, char c, @AbstractC21186d String replacement, @AbstractC21186d String missingDelimiterValue) {
        C19563ae.m10736f(replaceBefore, "$this$replaceBefore");
        C19563ae.m10736f(replacement, "replacement");
        C19563ae.m10736f(missingDelimiterValue, "missingDelimiterValue");
        String str = replaceBefore;
        int a = C19769o.m9735a((CharSequence) str, c, 0, false, 6, (Object) null);
        return a == -1 ? missingDelimiterValue : C19769o.m9728a((CharSequence) str, 0, a, (CharSequence) replacement).toString();
    }

    /* renamed from: a */
    public static /* synthetic */ String m9683a(String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 4) != 0) {
            str4 = str;
        }
        return C19769o.m9684a(str, str2, str3, str4);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final String m9684a(@AbstractC21186d String replaceBefore, @AbstractC21186d String delimiter, @AbstractC21186d String replacement, @AbstractC21186d String missingDelimiterValue) {
        C19563ae.m10736f(replaceBefore, "$this$replaceBefore");
        C19563ae.m10736f(delimiter, "delimiter");
        C19563ae.m10736f(replacement, "replacement");
        C19563ae.m10736f(missingDelimiterValue, "missingDelimiterValue");
        String str = replaceBefore;
        int a = C19769o.m9718a((CharSequence) str, delimiter, 0, false, 6, (Object) null);
        return a == -1 ? missingDelimiterValue : C19769o.m9728a((CharSequence) str, 0, a, (CharSequence) replacement).toString();
    }

    /* renamed from: b */
    public static /* synthetic */ String m9645b(String str, char c, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = str;
        }
        return C19769o.m9646b(str, c, str2, str3);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final String m9646b(@AbstractC21186d String replaceAfter, char c, @AbstractC21186d String replacement, @AbstractC21186d String missingDelimiterValue) {
        C19563ae.m10736f(replaceAfter, "$this$replaceAfter");
        C19563ae.m10736f(replacement, "replacement");
        C19563ae.m10736f(missingDelimiterValue, "missingDelimiterValue");
        String str = replaceAfter;
        int a = C19769o.m9735a((CharSequence) str, c, 0, false, 6, (Object) null);
        return a == -1 ? missingDelimiterValue : C19769o.m9728a((CharSequence) str, a + 1, replaceAfter.length(), (CharSequence) replacement).toString();
    }

    /* renamed from: b */
    public static /* synthetic */ String m9637b(String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 4) != 0) {
            str4 = str;
        }
        return C19769o.m9638b(str, str2, str3, str4);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final String m9638b(@AbstractC21186d String replaceAfter, @AbstractC21186d String delimiter, @AbstractC21186d String replacement, @AbstractC21186d String missingDelimiterValue) {
        C19563ae.m10736f(replaceAfter, "$this$replaceAfter");
        C19563ae.m10736f(delimiter, "delimiter");
        C19563ae.m10736f(replacement, "replacement");
        C19563ae.m10736f(missingDelimiterValue, "missingDelimiterValue");
        String str = replaceAfter;
        int a = C19769o.m9718a((CharSequence) str, delimiter, 0, false, 6, (Object) null);
        return a == -1 ? missingDelimiterValue : C19769o.m9728a((CharSequence) str, a + delimiter.length(), replaceAfter.length(), (CharSequence) replacement).toString();
    }

    /* renamed from: c */
    public static /* synthetic */ String m9613c(String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 4) != 0) {
            str4 = str;
        }
        return C19769o.m9614c(str, str2, str3, str4);
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final String m9614c(@AbstractC21186d String replaceAfterLast, @AbstractC21186d String delimiter, @AbstractC21186d String replacement, @AbstractC21186d String missingDelimiterValue) {
        C19563ae.m10736f(replaceAfterLast, "$this$replaceAfterLast");
        C19563ae.m10736f(delimiter, "delimiter");
        C19563ae.m10736f(replacement, "replacement");
        C19563ae.m10736f(missingDelimiterValue, "missingDelimiterValue");
        String str = replaceAfterLast;
        int b = C19769o.m9664b((CharSequence) str, delimiter, 0, false, 6, (Object) null);
        return b == -1 ? missingDelimiterValue : C19769o.m9728a((CharSequence) str, b + delimiter.length(), replaceAfterLast.length(), (CharSequence) replacement).toString();
    }

    /* renamed from: c */
    public static /* synthetic */ String m9619c(String str, char c, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = str;
        }
        return C19769o.m9620c(str, c, str2, str3);
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final String m9620c(@AbstractC21186d String replaceAfterLast, char c, @AbstractC21186d String replacement, @AbstractC21186d String missingDelimiterValue) {
        C19563ae.m10736f(replaceAfterLast, "$this$replaceAfterLast");
        C19563ae.m10736f(replacement, "replacement");
        C19563ae.m10736f(missingDelimiterValue, "missingDelimiterValue");
        String str = replaceAfterLast;
        int b = C19769o.m9676b((CharSequence) str, c, 0, false, 6, (Object) null);
        return b == -1 ? missingDelimiterValue : C19769o.m9728a((CharSequence) str, b + 1, replaceAfterLast.length(), (CharSequence) replacement).toString();
    }

    /* renamed from: d */
    public static /* synthetic */ String m9602d(String str, char c, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = str;
        }
        return C19769o.m9603d(str, c, str2, str3);
    }

    @AbstractC21186d
    /* renamed from: d */
    public static final String m9603d(@AbstractC21186d String replaceBeforeLast, char c, @AbstractC21186d String replacement, @AbstractC21186d String missingDelimiterValue) {
        C19563ae.m10736f(replaceBeforeLast, "$this$replaceBeforeLast");
        C19563ae.m10736f(replacement, "replacement");
        C19563ae.m10736f(missingDelimiterValue, "missingDelimiterValue");
        String str = replaceBeforeLast;
        int b = C19769o.m9676b((CharSequence) str, c, 0, false, 6, (Object) null);
        return b == -1 ? missingDelimiterValue : C19769o.m9728a((CharSequence) str, 0, b, (CharSequence) replacement).toString();
    }

    /* renamed from: d */
    public static /* synthetic */ String m9598d(String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 4) != 0) {
            str4 = str;
        }
        return C19769o.m9599d(str, str2, str3, str4);
    }

    @AbstractC21186d
    /* renamed from: d */
    public static final String m9599d(@AbstractC21186d String replaceBeforeLast, @AbstractC21186d String delimiter, @AbstractC21186d String replacement, @AbstractC21186d String missingDelimiterValue) {
        C19563ae.m10736f(replaceBeforeLast, "$this$replaceBeforeLast");
        C19563ae.m10736f(delimiter, "delimiter");
        C19563ae.m10736f(replacement, "replacement");
        C19563ae.m10736f(missingDelimiterValue, "missingDelimiterValue");
        String str = replaceBeforeLast;
        int b = C19769o.m9664b((CharSequence) str, delimiter, 0, false, 6, (Object) null);
        return b == -1 ? missingDelimiterValue : C19769o.m9728a((CharSequence) str, 0, b, (CharSequence) replacement).toString();
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final String m9706a(@AbstractC21186d CharSequence charSequence, Regex regex, String str) {
        return regex.replace(charSequence, str);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final String m9705a(@AbstractC21186d CharSequence charSequence, Regex regex, AbstractC19518b<? super AbstractC19761k, ? extends CharSequence> bVar) {
        return regex.replace(charSequence, bVar);
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final String m9656b(@AbstractC21186d CharSequence charSequence, Regex regex, String str) {
        return regex.replaceFirst(charSequence, str);
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final boolean m9709a(@AbstractC21186d CharSequence charSequence, Regex regex) {
        return regex.matches(charSequence);
    }

    /* renamed from: b */
    public static final boolean m9669b(@AbstractC21186d CharSequence regionMatchesImpl, int i, @AbstractC21186d CharSequence other, int i2, int i3, boolean z) {
        C19563ae.m10736f(regionMatchesImpl, "$this$regionMatchesImpl");
        C19563ae.m10736f(other, "other");
        if (i2 < 0 || i < 0 || i > regionMatchesImpl.length() - i3 || i2 > other.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!C19746a.m9963a(regionMatchesImpl.charAt(i + i4), other.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m9733a(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return C19769o.m9734a(charSequence, c, z);
    }

    /* renamed from: a */
    public static final boolean m9734a(@AbstractC21186d CharSequence startsWith, char c, boolean z) {
        C19563ae.m10736f(startsWith, "$this$startsWith");
        return startsWith.length() > 0 && C19746a.m9963a(startsWith.charAt(0), c, z);
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m9674b(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return C19769o.m9675b(charSequence, c, z);
    }

    /* renamed from: b */
    public static final boolean m9675b(@AbstractC21186d CharSequence endsWith, char c, boolean z) {
        C19563ae.m10736f(endsWith, "$this$endsWith");
        return endsWith.length() > 0 && C19746a.m9963a(endsWith.charAt(C19769o.m9591g(endsWith)), c, z);
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m9720a(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return C19769o.m9721a(charSequence, charSequence2, z);
    }

    /* renamed from: a */
    public static final boolean m9721a(@AbstractC21186d CharSequence startsWith, @AbstractC21186d CharSequence prefix, boolean z) {
        C19563ae.m10736f(startsWith, "$this$startsWith");
        C19563ae.m10736f(prefix, "prefix");
        if (z || !(startsWith instanceof String) || !(prefix instanceof String)) {
            return C19769o.m9669b(startsWith, 0, prefix, 0, prefix.length(), z);
        }
        return C19769o.m9761b((String) startsWith, (String) prefix, false, 2, (Object) null);
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m9723a(CharSequence charSequence, CharSequence charSequence2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return C19769o.m9724a(charSequence, charSequence2, i, z);
    }

    /* renamed from: a */
    public static final boolean m9724a(@AbstractC21186d CharSequence startsWith, @AbstractC21186d CharSequence prefix, int i, boolean z) {
        C19563ae.m10736f(startsWith, "$this$startsWith");
        C19563ae.m10736f(prefix, "prefix");
        if (z || !(startsWith instanceof String) || !(prefix instanceof String)) {
            return C19769o.m9669b(startsWith, i, prefix, 0, prefix.length(), z);
        }
        return C19769o.m9796a((String) startsWith, (String) prefix, i, false, 4, (Object) null);
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m9666b(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return C19769o.m9667b(charSequence, charSequence2, z);
    }

    /* renamed from: b */
    public static final boolean m9667b(@AbstractC21186d CharSequence endsWith, @AbstractC21186d CharSequence suffix, boolean z) {
        C19563ae.m10736f(endsWith, "$this$endsWith");
        C19563ae.m10736f(suffix, "suffix");
        if (z || !(endsWith instanceof String) || !(suffix instanceof String)) {
            return C19769o.m9669b(endsWith, endsWith.length() - suffix.length(), suffix, 0, suffix.length(), z);
        }
        return C19769o.m9754c((String) endsWith, (String) suffix, false, 2, (Object) null);
    }

    /* renamed from: c */
    public static /* synthetic */ String m9628c(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return C19769o.m9629c(charSequence, charSequence2, z);
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final String m9629c(@AbstractC21186d CharSequence commonPrefixWith, @AbstractC21186d CharSequence other, boolean z) {
        C19563ae.m10736f(commonPrefixWith, "$this$commonPrefixWith");
        C19563ae.m10736f(other, "other");
        int min = Math.min(commonPrefixWith.length(), other.length());
        int i = 0;
        while (i < min && C19746a.m9963a(commonPrefixWith.charAt(i), other.charAt(i), z)) {
            i++;
        }
        int i2 = i - 1;
        if (C19769o.m9673b(commonPrefixWith, i2) || C19769o.m9673b(other, i2)) {
            i--;
        }
        return commonPrefixWith.subSequence(0, i).toString();
    }

    /* renamed from: d */
    public static /* synthetic */ String m9608d(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return C19769o.m9609d(charSequence, charSequence2, z);
    }

    @AbstractC21186d
    /* renamed from: d */
    public static final String m9609d(@AbstractC21186d CharSequence commonSuffixWith, @AbstractC21186d CharSequence other, boolean z) {
        int length;
        C19563ae.m10736f(commonSuffixWith, "$this$commonSuffixWith");
        C19563ae.m10736f(other, "other");
        int length2 = commonSuffixWith.length();
        int min = Math.min(length2, other.length());
        int i = 0;
        while (i < min && C19746a.m9963a(commonSuffixWith.charAt((length2 - i) - 1), other.charAt((length - i) - 1), z)) {
            i++;
        }
        if (C19769o.m9673b(commonSuffixWith, (length2 - i) - 1) || C19769o.m9673b(other, (length - i) - 1)) {
            i--;
        }
        return commonSuffixWith.subSequence(length2 - i, length2).toString();
    }

    /* renamed from: a */
    public static /* synthetic */ int m9700a(CharSequence charSequence, char[] cArr, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return C19769o.m9703a(charSequence, cArr, i, z);
    }

    /* renamed from: a */
    public static final int m9703a(@AbstractC21186d CharSequence indexOfAny, @AbstractC21186d char[] chars, int i, boolean z) {
        boolean z2;
        C19563ae.m10736f(indexOfAny, "$this$indexOfAny");
        C19563ae.m10736f(chars, "chars");
        if (z || chars.length != 1 || !(indexOfAny instanceof String)) {
            int c = C19455o.m11083c(i, 0);
            int g = C19769o.m9591g(indexOfAny);
            if (c > g) {
                return -1;
            }
            while (true) {
                char charAt = indexOfAny.charAt(c);
                int length = chars.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z2 = false;
                        break;
                    } else if (C19746a.m9963a(chars[i2], charAt, z)) {
                        z2 = true;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (z2) {
                    return c;
                }
                if (c == g) {
                    return -1;
                }
                c++;
            }
        } else {
            return ((String) indexOfAny).indexOf(C19273l.m12404i(chars), i);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ int m9653b(CharSequence charSequence, char[] cArr, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = C19769o.m9591g(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return C19769o.m9654b(charSequence, cArr, i, z);
    }

    /* renamed from: b */
    public static final int m9654b(@AbstractC21186d CharSequence lastIndexOfAny, @AbstractC21186d char[] chars, int i, boolean z) {
        C19563ae.m10736f(lastIndexOfAny, "$this$lastIndexOfAny");
        C19563ae.m10736f(chars, "chars");
        if (z || chars.length != 1 || !(lastIndexOfAny instanceof String)) {
            for (int d = C19455o.m11069d(i, C19769o.m9591g(lastIndexOfAny)); d >= 0; d--) {
                char charAt = lastIndexOfAny.charAt(d);
                int length = chars.length;
                boolean z2 = false;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    } else if (C19746a.m9963a(chars[i2], charAt, z)) {
                        z2 = true;
                        break;
                    } else {
                        i2++;
                    }
                }
                if (z2) {
                    return d;
                }
            }
            return -1;
        }
        return ((String) lastIndexOfAny).lastIndexOf(C19273l.m12404i(chars), i);
    }

    /* renamed from: a */
    static /* synthetic */ int m9725a(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        return m9726a(charSequence, charSequence2, i, i2, z, (i3 & 16) != 0 ? false : z2);
    }

    /* renamed from: a */
    private static final int m9726a(@AbstractC21186d CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        C19448k kVar = !z2 ? new C19448k(C19455o.m11083c(i, 0), C19455o.m11069d(i2, charSequence.length())) : C19455o.m11160a(C19455o.m11069d(i, C19769o.m9591g(charSequence)), C19455o.m11083c(i2, 0));
        if (!(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            int a = kVar.m11199a();
            int b = kVar.m11198b();
            int c = kVar.m11197c();
            if (c >= 0) {
                if (a > b) {
                    return -1;
                }
            } else if (a < b) {
                return -1;
            }
            while (!C19769o.m9669b(charSequence2, 0, charSequence, a, charSequence2.length(), z)) {
                if (a == b) {
                    return -1;
                }
                a += c;
            }
            return a;
        }
        int a2 = kVar.m11199a();
        int b2 = kVar.m11198b();
        int c2 = kVar.m11197c();
        if (c2 >= 0) {
            if (a2 > b2) {
                return -1;
            }
        } else if (a2 < b2) {
            return -1;
        }
        while (!C19769o.m9801a((String) charSequence2, 0, (String) charSequence, a2, charSequence2.length(), z)) {
            if (a2 == b2) {
                return -1;
            }
            a2 += c2;
        }
        return a2;
    }

    /* renamed from: b */
    public static final Pair<Integer, String> m9661b(@AbstractC21186d CharSequence charSequence, Collection<String> collection, int i, boolean z, boolean z2) {
        Object obj;
        Object obj2;
        if (z || collection.size() != 1) {
            C19448k kVar = !z2 ? new C19448k(C19455o.m11083c(i, 0), charSequence.length()) : C19455o.m11160a(C19455o.m11069d(i, C19769o.m9591g(charSequence)), 0);
            if (charSequence instanceof String) {
                int a = kVar.m11199a();
                int b = kVar.m11198b();
                int c = kVar.m11197c();
                if (c < 0 ? a >= b : a <= b) {
                    while (true) {
                        Iterator<T> it2 = collection.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = it2.next();
                            String str = (String) obj2;
                            if (C19769o.m9801a(str, 0, (String) charSequence, a, str.length(), z)) {
                                break;
                            }
                        }
                        String str2 = (String) obj2;
                        if (str2 == null) {
                            if (a == b) {
                                break;
                            }
                            a += c;
                        } else {
                            return C19159ao.m14466a(Integer.valueOf(a), str2);
                        }
                    }
                }
            } else {
                int a2 = kVar.m11199a();
                int b2 = kVar.m11198b();
                int c2 = kVar.m11197c();
                if (c2 < 0 ? a2 >= b2 : a2 <= b2) {
                    while (true) {
                        Iterator<T> it3 = collection.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = it3.next();
                            String str3 = (String) obj;
                            if (C19769o.m9669b(str3, 0, charSequence, a2, str3.length(), z)) {
                                break;
                            }
                        }
                        String str4 = (String) obj;
                        if (str4 == null) {
                            if (a2 == b2) {
                                break;
                            }
                            a2 += c2;
                        } else {
                            return C19159ao.m14466a(Integer.valueOf(a2), str4);
                        }
                    }
                }
            }
            return null;
        }
        String str5 = (String) C19309u.m13855k((Iterable<? extends Object>) collection);
        int a3 = !z2 ? C19769o.m9718a(charSequence, str5, i, false, 4, (Object) null) : C19769o.m9664b(charSequence, str5, i, false, 4, (Object) null);
        if (a3 < 0) {
            return null;
        }
        return C19159ao.m14466a(Integer.valueOf(a3), str5);
    }

    /* renamed from: a */
    public static /* synthetic */ Pair m9715a(CharSequence charSequence, Collection collection, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return C19769o.m9716a(charSequence, collection, i, z);
    }

    @AbstractC21187e
    /* renamed from: a */
    public static final Pair<Integer, String> m9716a(@AbstractC21186d CharSequence findAnyOf, @AbstractC21186d Collection<String> strings, int i, boolean z) {
        C19563ae.m10736f(findAnyOf, "$this$findAnyOf");
        C19563ae.m10736f(strings, "strings");
        return m9661b(findAnyOf, strings, i, z, false);
    }

    /* renamed from: b */
    public static /* synthetic */ Pair m9662b(CharSequence charSequence, Collection collection, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = C19769o.m9591g(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return C19769o.m9663b(charSequence, collection, i, z);
    }

    @AbstractC21187e
    /* renamed from: b */
    public static final Pair<Integer, String> m9663b(@AbstractC21186d CharSequence findLastAnyOf, @AbstractC21186d Collection<String> strings, int i, boolean z) {
        C19563ae.m10736f(findLastAnyOf, "$this$findLastAnyOf");
        C19563ae.m10736f(strings, "strings");
        return m9661b(findLastAnyOf, strings, i, z, true);
    }

    /* renamed from: c */
    public static /* synthetic */ int m9626c(CharSequence charSequence, Collection collection, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return C19769o.m9627c(charSequence, collection, i, z);
    }

    /* renamed from: c */
    public static final int m9627c(@AbstractC21186d CharSequence indexOfAny, @AbstractC21186d Collection<String> strings, int i, boolean z) {
        Integer first;
        C19563ae.m10736f(indexOfAny, "$this$indexOfAny");
        C19563ae.m10736f(strings, "strings");
        Pair<Integer, String> b = m9661b(indexOfAny, strings, i, z, false);
        if (b == null || (first = b.getFirst()) == null) {
            return -1;
        }
        return first.intValue();
    }

    /* renamed from: d */
    public static /* synthetic */ int m9606d(CharSequence charSequence, Collection collection, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = C19769o.m9591g(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return C19769o.m9607d(charSequence, collection, i, z);
    }

    /* renamed from: d */
    public static final int m9607d(@AbstractC21186d CharSequence lastIndexOfAny, @AbstractC21186d Collection<String> strings, int i, boolean z) {
        Integer first;
        C19563ae.m10736f(lastIndexOfAny, "$this$lastIndexOfAny");
        C19563ae.m10736f(strings, "strings");
        Pair<Integer, String> b = m9661b(lastIndexOfAny, strings, i, z, true);
        if (b == null || (first = b.getFirst()) == null) {
            return -1;
        }
        return first.intValue();
    }

    /* renamed from: a */
    public static /* synthetic */ int m9735a(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return C19769o.m9736a(charSequence, c, i, z);
    }

    /* renamed from: a */
    public static final int m9736a(@AbstractC21186d CharSequence indexOf, char c, int i, boolean z) {
        C19563ae.m10736f(indexOf, "$this$indexOf");
        return (z || !(indexOf instanceof String)) ? C19769o.m9703a(indexOf, new char[]{c}, i, z) : ((String) indexOf).indexOf(c, i);
    }

    /* renamed from: a */
    public static /* synthetic */ int m9718a(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return C19769o.m9719a(charSequence, str, i, z);
    }

    /* renamed from: a */
    public static final int m9719a(@AbstractC21186d CharSequence indexOf, @AbstractC21186d String string, int i, boolean z) {
        C19563ae.m10736f(indexOf, "$this$indexOf");
        C19563ae.m10736f(string, "string");
        if (z || !(indexOf instanceof String)) {
            return m9725a(indexOf, (CharSequence) string, i, indexOf.length(), z, false, 16, (Object) null);
        }
        return ((String) indexOf).indexOf(string, i);
    }

    /* renamed from: b */
    public static /* synthetic */ int m9676b(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = C19769o.m9591g(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return C19769o.m9677b(charSequence, c, i, z);
    }

    /* renamed from: b */
    public static final int m9677b(@AbstractC21186d CharSequence lastIndexOf, char c, int i, boolean z) {
        C19563ae.m10736f(lastIndexOf, "$this$lastIndexOf");
        return (z || !(lastIndexOf instanceof String)) ? C19769o.m9654b(lastIndexOf, new char[]{c}, i, z) : ((String) lastIndexOf).lastIndexOf(c, i);
    }

    /* renamed from: b */
    public static /* synthetic */ int m9664b(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = C19769o.m9591g(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return C19769o.m9665b(charSequence, str, i, z);
    }

    /* renamed from: b */
    public static final int m9665b(@AbstractC21186d CharSequence lastIndexOf, @AbstractC21186d String string, int i, boolean z) {
        C19563ae.m10736f(lastIndexOf, "$this$lastIndexOf");
        C19563ae.m10736f(string, "string");
        if (z || !(lastIndexOf instanceof String)) {
            return m9726a(lastIndexOf, (CharSequence) string, i, 0, z, true);
        }
        return ((String) lastIndexOf).lastIndexOf(string, i);
    }

    /* renamed from: e */
    public static /* synthetic */ boolean m9595e(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return C19769o.m9596e(charSequence, charSequence2, z);
    }

    /* renamed from: e */
    public static final boolean m9596e(@AbstractC21186d CharSequence contains, @AbstractC21186d CharSequence other, boolean z) {
        C19563ae.m10736f(contains, "$this$contains");
        C19563ae.m10736f(other, "other");
        if (other instanceof String) {
            if (C19769o.m9718a(contains, (String) other, 0, z, 2, (Object) null) >= 0) {
                return true;
            }
        } else if (m9725a(contains, other, 0, contains.length(), z, false, 16, (Object) null) >= 0) {
            return true;
        }
        return false;
    }

    /* renamed from: c */
    public static /* synthetic */ boolean m9631c(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return C19769o.m9632c(charSequence, c, z);
    }

    /* renamed from: c */
    public static final boolean m9632c(@AbstractC21186d CharSequence contains, char c, boolean z) {
        C19563ae.m10736f(contains, "$this$contains");
        return C19769o.m9735a(contains, c, 0, z, 2, (Object) null) >= 0;
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final boolean m9657b(@AbstractC21186d CharSequence contains, Regex regex) {
        C19563ae.m10736f(contains, "$this$contains");
        return regex.containsMatchIn(contains);
    }

    /* renamed from: a */
    static /* synthetic */ AbstractC19710m m9701a(CharSequence charSequence, char[] cArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return m9702a(charSequence, cArr, i, z, i2);
    }

    /* renamed from: a */
    private static final AbstractC19710m<C19448k> m9702a(@AbstractC21186d CharSequence charSequence, char[] cArr, int i, boolean z, int i2) {
        if (i2 >= 0) {
            return new C19755f(charSequence, i, i2, new StringsKt__StringsKt$rangesDelimitedBy$2(cArr, z));
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i2 + '.').toString());
    }

    /* renamed from: a */
    static /* synthetic */ AbstractC19710m m9696a(CharSequence charSequence, String[] strArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return m9697a(charSequence, strArr, i, z, i2);
    }

    /* renamed from: a */
    private static final AbstractC19710m<C19448k> m9697a(@AbstractC21186d CharSequence charSequence, String[] strArr, int i, boolean z, int i2) {
        if (i2 >= 0) {
            return new C19755f(charSequence, i, i2, new StringsKt__StringsKt$rangesDelimitedBy$4(C19273l.m13346d((Object[]) strArr), z));
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i2 + '.').toString());
    }

    /* renamed from: a */
    public static /* synthetic */ AbstractC19710m m9694a(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return C19769o.m9695a(charSequence, strArr, z, i);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final AbstractC19710m<String> m9695a(@AbstractC21186d CharSequence splitToSequence, @AbstractC21186d String[] delimiters, boolean z, int i) {
        C19563ae.m10736f(splitToSequence, "$this$splitToSequence");
        C19563ae.m10736f(delimiters, "delimiters");
        return C19713p.m10067u(m9696a(splitToSequence, delimiters, 0, z, i, 2, (Object) null), new StringsKt__StringsKt$splitToSequence$1(splitToSequence));
    }

    /* renamed from: b */
    public static /* synthetic */ List m9649b(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return C19769o.m9650b(charSequence, strArr, z, i);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final List<String> m9650b(@AbstractC21186d CharSequence split, @AbstractC21186d String[] delimiters, boolean z, int i) {
        C19563ae.m10736f(split, "$this$split");
        C19563ae.m10736f(delimiters, "delimiters");
        if (delimiters.length == 1) {
            boolean z2 = false;
            String str = delimiters[0];
            if (str.length() == 0) {
                z2 = true;
            }
            if (!z2) {
                return m9717a(split, str, z, i);
            }
        }
        Iterable<C19448k> H = C19713p.m10181H(m9696a(split, delimiters, 0, z, i, 2, (Object) null));
        ArrayList arrayList = new ArrayList(C19309u.m11516a(H, 10));
        for (C19448k kVar : H) {
            arrayList.add(C19769o.m9660b(split, kVar));
        }
        return arrayList;
    }

    /* renamed from: a */
    public static /* synthetic */ AbstractC19710m m9698a(CharSequence charSequence, char[] cArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return C19769o.m9699a(charSequence, cArr, z, i);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final AbstractC19710m<String> m9699a(@AbstractC21186d CharSequence splitToSequence, @AbstractC21186d char[] delimiters, boolean z, int i) {
        C19563ae.m10736f(splitToSequence, "$this$splitToSequence");
        C19563ae.m10736f(delimiters, "delimiters");
        return C19713p.m10067u(m9701a(splitToSequence, delimiters, 0, z, i, 2, (Object) null), new StringsKt__StringsKt$splitToSequence$2(splitToSequence));
    }

    /* renamed from: b */
    public static /* synthetic */ List m9651b(CharSequence charSequence, char[] cArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return C19769o.m9652b(charSequence, cArr, z, i);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final List<String> m9652b(@AbstractC21186d CharSequence split, @AbstractC21186d char[] delimiters, boolean z, int i) {
        C19563ae.m10736f(split, "$this$split");
        C19563ae.m10736f(delimiters, "delimiters");
        if (delimiters.length == 1) {
            return m9717a(split, String.valueOf(delimiters[0]), z, i);
        }
        Iterable<C19448k> H = C19713p.m10181H(m9701a(split, delimiters, 0, z, i, 2, (Object) null));
        ArrayList arrayList = new ArrayList(C19309u.m11516a(H, 10));
        for (C19448k kVar : H) {
            arrayList.add(C19769o.m9660b(split, kVar));
        }
        return arrayList;
    }

    /* renamed from: a */
    private static final List<String> m9717a(@AbstractC21186d CharSequence charSequence, String str, boolean z, int i) {
        int i2 = 0;
        if (i >= 0) {
            int a = C19769o.m9719a(charSequence, str, 0, z);
            if (a == -1 || i == 1) {
                return C19309u.m11555a(charSequence.toString());
            }
            boolean z2 = i > 0;
            int i3 = 10;
            if (z2) {
                i3 = C19455o.m11069d(i, 10);
            }
            ArrayList arrayList = new ArrayList(i3);
            do {
                arrayList.add(charSequence.subSequence(i2, a).toString());
                i2 = str.length() + a;
                if (z2 && arrayList.size() == i - 1) {
                    break;
                }
                a = C19769o.m9719a(charSequence, str, i2, z);
            } while (a != -1);
            arrayList.add(charSequence.subSequence(i2, charSequence.length()).toString());
            return arrayList;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i + '.').toString());
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final List<String> m9708a(@AbstractC21186d CharSequence charSequence, Regex regex, int i) {
        return regex.split(charSequence, i);
    }

    @AbstractC21186d
    /* renamed from: h */
    public static final AbstractC19710m<String> m9590h(@AbstractC21186d CharSequence lineSequence) {
        C19563ae.m10736f(lineSequence, "$this$lineSequence");
        return C19769o.m9694a(lineSequence, new String[]{"\r\n", "\n", "\r"}, false, 0, 6, (Object) null);
    }

    @AbstractC21186d
    /* renamed from: i */
    public static final List<String> m9589i(@AbstractC21186d CharSequence lines) {
        C19563ae.m10736f(lines, "$this$lines");
        return C19713p.m10076q(C19769o.m9590h(lines));
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final CharSequence m9704a(@AbstractC21186d CharSequence trim, @AbstractC21186d char... chars) {
        C19563ae.m10736f(trim, "$this$trim");
        C19563ae.m10736f(chars, "chars");
        int length = trim.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean b = C19273l.m12823b(chars, trim.charAt(!z ? i : length));
            if (!z) {
                if (!b) {
                    z = true;
                } else {
                    i++;
                }
            } else if (!b) {
                break;
            } else {
                length--;
            }
        }
        return trim.subSequence(i, length + 1);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final String m9679a(@AbstractC21186d String trim, @AbstractC21186d char... chars) {
        C19563ae.m10736f(trim, "$this$trim");
        C19563ae.m10736f(chars, "chars");
        String str = trim;
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean b = C19273l.m12823b(chars, str.charAt(!z ? i : length));
            if (!z) {
                if (!b) {
                    z = true;
                } else {
                    i++;
                }
            } else if (!b) {
                break;
            } else {
                length--;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final CharSequence m9655b(@AbstractC21186d CharSequence trimStart, @AbstractC21186d char... chars) {
        C19563ae.m10736f(trimStart, "$this$trimStart");
        C19563ae.m10736f(chars, "chars");
        int length = trimStart.length();
        for (int i = 0; i < length; i++) {
            if (!C19273l.m12823b(chars, trimStart.charAt(i))) {
                return trimStart.subSequence(i, trimStart.length());
            }
        }
        return "";
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final String m9634b(@AbstractC21186d String trimStart, @AbstractC21186d char... chars) {
        String str;
        C19563ae.m10736f(trimStart, "$this$trimStart");
        C19563ae.m10736f(chars, "chars");
        String str2 = trimStart;
        int length = str2.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            } else if (!C19273l.m12823b(chars, str2.charAt(i))) {
                str = str2.subSequence(i, str2.length());
                break;
            } else {
                i++;
            }
        }
        return str.toString();
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final CharSequence m9623c(@AbstractC21186d CharSequence trimEnd, @AbstractC21186d char... chars) {
        C19563ae.m10736f(trimEnd, "$this$trimEnd");
        C19563ae.m10736f(chars, "chars");
        int length = trimEnd.length();
        do {
            length--;
            if (length < 0) {
                return "";
            }
        } while (C19273l.m12823b(chars, trimEnd.charAt(length)));
        return trimEnd.subSequence(0, length + 1);
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final String m9611c(@AbstractC21186d String trimEnd, @AbstractC21186d char... chars) {
        String str;
        C19563ae.m10736f(trimEnd, "$this$trimEnd");
        C19563ae.m10736f(chars, "chars");
        String str2 = trimEnd;
        int length = str2.length();
        while (true) {
            length--;
            if (length >= 0) {
                if (!C19273l.m12823b(chars, str2.charAt(length))) {
                    str = str2.subSequence(0, length + 1);
                    break;
                }
            } else {
                break;
            }
        }
        return str.toString();
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final CharSequence m9678b(@AbstractC21186d CharSequence trim) {
        C19563ae.m10736f(trim, "$this$trim");
        int length = trim.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean a = C19746a.m9984a(trim.charAt(!z ? i : length));
            if (!z) {
                if (!a) {
                    z = true;
                } else {
                    i++;
                }
            } else if (!a) {
                break;
            } else {
                length--;
            }
        }
        return trim.subSequence(i, length + 1);
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final CharSequence m9633c(@AbstractC21186d CharSequence trimStart) {
        C19563ae.m10736f(trimStart, "$this$trimStart");
        int length = trimStart.length();
        for (int i = 0; i < length; i++) {
            if (!C19746a.m9984a(trimStart.charAt(i))) {
                return trimStart.subSequence(i, trimStart.length());
            }
        }
        return "";
    }

    @AbstractC21186d
    /* renamed from: d */
    public static final CharSequence m9610d(@AbstractC21186d CharSequence trimEnd) {
        C19563ae.m10736f(trimEnd, "$this$trimEnd");
        int length = trimEnd.length();
        do {
            length--;
            if (length < 0) {
                return "";
            }
        } while (C19746a.m9984a(trimEnd.charAt(length)));
        return trimEnd.subSequence(0, length + 1);
    }

    /* renamed from: a */
    static /* synthetic */ List m9707a(CharSequence charSequence, Regex regex, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return regex.split(charSequence, i);
    }
}
