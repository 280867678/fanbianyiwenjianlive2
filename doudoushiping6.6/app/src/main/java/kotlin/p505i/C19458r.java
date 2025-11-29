package kotlin.p505i;

import android.support.p014f.C0460a;
import java.util.NoSuchElementException;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19199c;
import kotlin.AbstractC19741t;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.AbstractC19544e;
import kotlin.jvm.internal.C19563ae;
import kotlin.p505i.C19433a;
import kotlin.p505i.C19445i;
import kotlin.p505i.C19450l;
import kotlin.random.AbstractC19648e;
import kotlin.random.C19651f;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000n\n\u0002\b\u0002\n\u0002\u0010\u000f\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\u0010\u0006\n\u0002\u0010\u0007\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\u0010\n\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u001a'\u0010\u0000\u001a\u0002H\u0001\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002*\u0002H\u00012\u0006\u0010\u0003\u001a\u0002H\u0001¢\u0006\u0002\u0010\u0004\u001a\u0012\u0010\u0000\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0005\u001a\u0012\u0010\u0000\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006\u001a\u0012\u0010\u0000\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0007\u001a\u0012\u0010\u0000\u001a\u00020\b*\u00020\b2\u0006\u0010\u0003\u001a\u00020\b\u001a\u0012\u0010\u0000\u001a\u00020\t*\u00020\t2\u0006\u0010\u0003\u001a\u00020\t\u001a\u0012\u0010\u0000\u001a\u00020\n*\u00020\n2\u0006\u0010\u0003\u001a\u00020\n\u001a'\u0010\u000b\u001a\u0002H\u0001\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002*\u0002H\u00012\u0006\u0010\f\u001a\u0002H\u0001¢\u0006\u0002\u0010\u0004\u001a\u0012\u0010\u000b\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005\u001a\u0012\u0010\u000b\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006\u001a\u0012\u0010\u000b\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007\u001a\u0012\u0010\u000b\u001a\u00020\b*\u00020\b2\u0006\u0010\f\u001a\u00020\b\u001a\u0012\u0010\u000b\u001a\u00020\t*\u00020\t2\u0006\u0010\f\u001a\u00020\t\u001a\u0012\u0010\u000b\u001a\u00020\n*\u00020\n2\u0006\u0010\f\u001a\u00020\n\u001a3\u0010\r\u001a\u0002H\u0001\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002*\u0002H\u00012\b\u0010\u0003\u001a\u0004\u0018\u0001H\u00012\b\u0010\f\u001a\u0004\u0018\u0001H\u0001¢\u0006\u0002\u0010\u000e\u001a/\u0010\r\u001a\u0002H\u0001\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002*\u0002H\u00012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0010H\u0007¢\u0006\u0002\u0010\u0011\u001a-\u0010\r\u001a\u0002H\u0001\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002*\u0002H\u00012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0012¢\u0006\u0002\u0010\u0013\u001a\u001a\u0010\r\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0005\u001a\u001a\u0010\r\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006\u001a\u001a\u0010\r\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007\u001a\u001a\u0010\r\u001a\u00020\b*\u00020\b2\u0006\u0010\u0003\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b\u001a\u0018\u0010\r\u001a\u00020\b*\u00020\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0012\u001a\u001a\u0010\r\u001a\u00020\t*\u00020\t2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t\u001a\u0018\u0010\r\u001a\u00020\t*\u00020\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0012\u001a\u001a\u0010\r\u001a\u00020\n*\u00020\n2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n\u001a\u001c\u0010\u0014\u001a\u00020\u0015*\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0087\n¢\u0006\u0002\u0010\u0019\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u001a\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0002\b\u001b\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u001a\u001a\u00020\u0007H\u0087\u0002¢\u0006\u0002\b\u001b\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u001a\u001a\u00020\bH\u0087\u0002¢\u0006\u0002\b\u001b\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u001a\u001a\u00020\tH\u0087\u0002¢\u0006\u0002\b\u001b\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00050\u00122\u0006\u0010\u001a\u001a\u00020\nH\u0087\u0002¢\u0006\u0002\b\u001b\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\u001a\u001a\u00020\u0005H\u0087\u0002¢\u0006\u0002\b\u001c\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\u001a\u001a\u00020\u0007H\u0087\u0002¢\u0006\u0002\b\u001c\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\u001a\u001a\u00020\bH\u0087\u0002¢\u0006\u0002\b\u001c\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\u001a\u001a\u00020\tH\u0087\u0002¢\u0006\u0002\b\u001c\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00060\u00122\u0006\u0010\u001a\u001a\u00020\nH\u0087\u0002¢\u0006\u0002\b\u001c\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00070\u00122\u0006\u0010\u001a\u001a\u00020\u0005H\u0087\u0002¢\u0006\u0002\b\u001d\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00070\u00122\u0006\u0010\u001a\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0002\b\u001d\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00070\u00122\u0006\u0010\u001a\u001a\u00020\bH\u0087\u0002¢\u0006\u0002\b\u001d\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00070\u00122\u0006\u0010\u001a\u001a\u00020\tH\u0087\u0002¢\u0006\u0002\b\u001d\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00070\u00122\u0006\u0010\u001a\u001a\u00020\nH\u0087\u0002¢\u0006\u0002\b\u001d\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\b0\u00122\u0006\u0010\u001a\u001a\u00020\u0005H\u0087\u0002¢\u0006\u0002\b\u001e\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\b0\u00122\u0006\u0010\u001a\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0002\b\u001e\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\b0\u00122\u0006\u0010\u001a\u001a\u00020\u0007H\u0087\u0002¢\u0006\u0002\b\u001e\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\b0\u00122\u0006\u0010\u001a\u001a\u00020\tH\u0087\u0002¢\u0006\u0002\b\u001e\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\b0\u00122\u0006\u0010\u001a\u001a\u00020\nH\u0087\u0002¢\u0006\u0002\b\u001e\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\t0\u00122\u0006\u0010\u001a\u001a\u00020\u0005H\u0087\u0002¢\u0006\u0002\b\u001f\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\t0\u00122\u0006\u0010\u001a\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0002\b\u001f\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\t0\u00122\u0006\u0010\u001a\u001a\u00020\u0007H\u0087\u0002¢\u0006\u0002\b\u001f\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\t0\u00122\u0006\u0010\u001a\u001a\u00020\bH\u0087\u0002¢\u0006\u0002\b\u001f\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\t0\u00122\u0006\u0010\u001a\u001a\u00020\nH\u0087\u0002¢\u0006\u0002\b\u001f\u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\n0\u00122\u0006\u0010\u001a\u001a\u00020\u0005H\u0087\u0002¢\u0006\u0002\b \u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\n0\u00122\u0006\u0010\u001a\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0002\b \u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\n0\u00122\u0006\u0010\u001a\u001a\u00020\u0007H\u0087\u0002¢\u0006\u0002\b \u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\n0\u00122\u0006\u0010\u001a\u001a\u00020\bH\u0087\u0002¢\u0006\u0002\b \u001a \u0010\u0014\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\n0\u00122\u0006\u0010\u001a\u001a\u00020\tH\u0087\u0002¢\u0006\u0002\b \u001a\u001c\u0010\u0014\u001a\u00020\u0015*\u00020!2\b\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0087\n¢\u0006\u0002\u0010\"\u001a\u001c\u0010\u0014\u001a\u00020\u0015*\u00020#2\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0087\n¢\u0006\u0002\u0010$\u001a\u0015\u0010%\u001a\u00020&*\u00020\u00052\u0006\u0010'\u001a\u00020\u0005H\u0086\u0004\u001a\u0015\u0010%\u001a\u00020&*\u00020\u00052\u0006\u0010'\u001a\u00020\bH\u0086\u0004\u001a\u0015\u0010%\u001a\u00020(*\u00020\u00052\u0006\u0010'\u001a\u00020\tH\u0086\u0004\u001a\u0015\u0010%\u001a\u00020&*\u00020\u00052\u0006\u0010'\u001a\u00020\nH\u0086\u0004\u001a\u0015\u0010%\u001a\u00020)*\u00020\u00182\u0006\u0010'\u001a\u00020\u0018H\u0086\u0004\u001a\u0015\u0010%\u001a\u00020&*\u00020\b2\u0006\u0010'\u001a\u00020\u0005H\u0086\u0004\u001a\u0015\u0010%\u001a\u00020&*\u00020\b2\u0006\u0010'\u001a\u00020\bH\u0086\u0004\u001a\u0015\u0010%\u001a\u00020(*\u00020\b2\u0006\u0010'\u001a\u00020\tH\u0086\u0004\u001a\u0015\u0010%\u001a\u00020&*\u00020\b2\u0006\u0010'\u001a\u00020\nH\u0086\u0004\u001a\u0015\u0010%\u001a\u00020(*\u00020\t2\u0006\u0010'\u001a\u00020\u0005H\u0086\u0004\u001a\u0015\u0010%\u001a\u00020(*\u00020\t2\u0006\u0010'\u001a\u00020\bH\u0086\u0004\u001a\u0015\u0010%\u001a\u00020(*\u00020\t2\u0006\u0010'\u001a\u00020\tH\u0086\u0004\u001a\u0015\u0010%\u001a\u00020(*\u00020\t2\u0006\u0010'\u001a\u00020\nH\u0086\u0004\u001a\u0015\u0010%\u001a\u00020&*\u00020\n2\u0006\u0010'\u001a\u00020\u0005H\u0086\u0004\u001a\u0015\u0010%\u001a\u00020&*\u00020\n2\u0006\u0010'\u001a\u00020\bH\u0086\u0004\u001a\u0015\u0010%\u001a\u00020(*\u00020\n2\u0006\u0010'\u001a\u00020\tH\u0086\u0004\u001a\u0015\u0010%\u001a\u00020&*\u00020\n2\u0006\u0010'\u001a\u00020\nH\u0086\u0004\u001a\r\u0010*\u001a\u00020\u0018*\u00020\u0016H\u0087\b\u001a\u0014\u0010*\u001a\u00020\u0018*\u00020\u00162\u0006\u0010*\u001a\u00020+H\u0007\u001a\r\u0010*\u001a\u00020\b*\u00020!H\u0087\b\u001a\u0014\u0010*\u001a\u00020\b*\u00020!2\u0006\u0010*\u001a\u00020+H\u0007\u001a\r\u0010*\u001a\u00020\t*\u00020#H\u0087\b\u001a\u0014\u0010*\u001a\u00020\t*\u00020#2\u0006\u0010*\u001a\u00020+H\u0007\u001a\n\u0010,\u001a\u00020)*\u00020)\u001a\n\u0010,\u001a\u00020&*\u00020&\u001a\n\u0010,\u001a\u00020(*\u00020(\u001a\u0015\u0010-\u001a\u00020)*\u00020)2\u0006\u0010-\u001a\u00020\bH\u0086\u0004\u001a\u0015\u0010-\u001a\u00020&*\u00020&2\u0006\u0010-\u001a\u00020\bH\u0086\u0004\u001a\u0015\u0010-\u001a\u00020(*\u00020(2\u0006\u0010-\u001a\u00020\tH\u0086\u0004\u001a\u0013\u0010.\u001a\u0004\u0018\u00010\u0005*\u00020\u0006H\u0000¢\u0006\u0002\u0010/\u001a\u0013\u0010.\u001a\u0004\u0018\u00010\u0005*\u00020\u0007H\u0000¢\u0006\u0002\u00100\u001a\u0013\u0010.\u001a\u0004\u0018\u00010\u0005*\u00020\bH\u0000¢\u0006\u0002\u00101\u001a\u0013\u0010.\u001a\u0004\u0018\u00010\u0005*\u00020\tH\u0000¢\u0006\u0002\u00102\u001a\u0013\u0010.\u001a\u0004\u0018\u00010\u0005*\u00020\nH\u0000¢\u0006\u0002\u00103\u001a\u0013\u00104\u001a\u0004\u0018\u00010\b*\u00020\u0006H\u0000¢\u0006\u0002\u00105\u001a\u0013\u00104\u001a\u0004\u0018\u00010\b*\u00020\u0007H\u0000¢\u0006\u0002\u00106\u001a\u0013\u00104\u001a\u0004\u0018\u00010\b*\u00020\tH\u0000¢\u0006\u0002\u00107\u001a\u0013\u00108\u001a\u0004\u0018\u00010\t*\u00020\u0006H\u0000¢\u0006\u0002\u00109\u001a\u0013\u00108\u001a\u0004\u0018\u00010\t*\u00020\u0007H\u0000¢\u0006\u0002\u0010:\u001a\u0013\u0010;\u001a\u0004\u0018\u00010\n*\u00020\u0006H\u0000¢\u0006\u0002\u0010<\u001a\u0013\u0010;\u001a\u0004\u0018\u00010\n*\u00020\u0007H\u0000¢\u0006\u0002\u0010=\u001a\u0013\u0010;\u001a\u0004\u0018\u00010\n*\u00020\bH\u0000¢\u0006\u0002\u0010>\u001a\u0013\u0010;\u001a\u0004\u0018\u00010\n*\u00020\tH\u0000¢\u0006\u0002\u0010?\u001a\u0015\u0010@\u001a\u00020!*\u00020\u00052\u0006\u0010'\u001a\u00020\u0005H\u0086\u0004\u001a\u0015\u0010@\u001a\u00020!*\u00020\u00052\u0006\u0010'\u001a\u00020\bH\u0086\u0004\u001a\u0015\u0010@\u001a\u00020#*\u00020\u00052\u0006\u0010'\u001a\u00020\tH\u0086\u0004\u001a\u0015\u0010@\u001a\u00020!*\u00020\u00052\u0006\u0010'\u001a\u00020\nH\u0086\u0004\u001a\u0015\u0010@\u001a\u00020\u0016*\u00020\u00182\u0006\u0010'\u001a\u00020\u0018H\u0086\u0004\u001a\u0015\u0010@\u001a\u00020!*\u00020\b2\u0006\u0010'\u001a\u00020\u0005H\u0086\u0004\u001a\u0015\u0010@\u001a\u00020!*\u00020\b2\u0006\u0010'\u001a\u00020\bH\u0086\u0004\u001a\u0015\u0010@\u001a\u00020#*\u00020\b2\u0006\u0010'\u001a\u00020\tH\u0086\u0004\u001a\u0015\u0010@\u001a\u00020!*\u00020\b2\u0006\u0010'\u001a\u00020\nH\u0086\u0004\u001a\u0015\u0010@\u001a\u00020#*\u00020\t2\u0006\u0010'\u001a\u00020\u0005H\u0086\u0004\u001a\u0015\u0010@\u001a\u00020#*\u00020\t2\u0006\u0010'\u001a\u00020\bH\u0086\u0004\u001a\u0015\u0010@\u001a\u00020#*\u00020\t2\u0006\u0010'\u001a\u00020\tH\u0086\u0004\u001a\u0015\u0010@\u001a\u00020#*\u00020\t2\u0006\u0010'\u001a\u00020\nH\u0086\u0004\u001a\u0015\u0010@\u001a\u00020!*\u00020\n2\u0006\u0010'\u001a\u00020\u0005H\u0086\u0004\u001a\u0015\u0010@\u001a\u00020!*\u00020\n2\u0006\u0010'\u001a\u00020\bH\u0086\u0004\u001a\u0015\u0010@\u001a\u00020#*\u00020\n2\u0006\u0010'\u001a\u00020\tH\u0086\u0004\u001a\u0015\u0010@\u001a\u00020!*\u00020\n2\u0006\u0010'\u001a\u00020\nH\u0086\u0004¨\u0006A"}, m10020e = {"coerceAtLeast", C0460a.f1912er, "", "minimumValue", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;", "", "", "", "", "", "", "coerceAtMost", "maximumValue", "coerceIn", "(Ljava/lang/Comparable;Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;", "range", "Lkotlin/ranges/ClosedFloatingPointRange;", "(Ljava/lang/Comparable;Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;", "Lkotlin/ranges/ClosedRange;", "(Ljava/lang/Comparable;Lkotlin/ranges/ClosedRange;)Ljava/lang/Comparable;", "contains", "", "Lkotlin/ranges/CharRange;", "element", "", "(Lkotlin/ranges/CharRange;Ljava/lang/Character;)Z", "value", "byteRangeContains", "doubleRangeContains", "floatRangeContains", "intRangeContains", "longRangeContains", "shortRangeContains", "Lkotlin/ranges/IntRange;", "(Lkotlin/ranges/IntRange;Ljava/lang/Integer;)Z", "Lkotlin/ranges/LongRange;", "(Lkotlin/ranges/LongRange;Ljava/lang/Long;)Z", "downTo", "Lkotlin/ranges/IntProgression;", "to", "Lkotlin/ranges/LongProgression;", "Lkotlin/ranges/CharProgression;", "random", "Lkotlin/random/Random;", "reversed", "step", "toByteExactOrNull", "(D)Ljava/lang/Byte;", "(F)Ljava/lang/Byte;", "(I)Ljava/lang/Byte;", "(J)Ljava/lang/Byte;", "(S)Ljava/lang/Byte;", "toIntExactOrNull", "(D)Ljava/lang/Integer;", "(F)Ljava/lang/Integer;", "(J)Ljava/lang/Integer;", "toLongExactOrNull", "(D)Ljava/lang/Long;", "(F)Ljava/lang/Long;", "toShortExactOrNull", "(D)Ljava/lang/Short;", "(F)Ljava/lang/Short;", "(I)Ljava/lang/Short;", "(J)Ljava/lang/Short;", "until", "kotlin-stdlib"}, m10019f = "kotlin/ranges/RangesKt", m10017h = 1)
/* renamed from: kotlin.i.r */
/* loaded from: classes3.dex */
public class C19458r extends C19457q {
    /* renamed from: b */
    public static final double m11112b(double d, double d2) {
        return d < d2 ? d2 : d;
    }

    /* renamed from: b */
    public static final float m11110b(float f, float f2) {
        return f < f2 ? f2 : f;
    }

    /* renamed from: c */
    public static final byte m11088c(byte b, byte b2) {
        return b < b2 ? b2 : b;
    }

    /* renamed from: c */
    public static final double m11086c(double d, double d2) {
        return d > d2 ? d2 : d;
    }

    /* renamed from: c */
    public static final float m11084c(float f, float f2) {
        return f > f2 ? f2 : f;
    }

    /* renamed from: c */
    public static final int m11083c(int i, int i2) {
        return i < i2 ? i2 : i;
    }

    /* renamed from: c */
    public static final long m11081c(long j, long j2) {
        return j < j2 ? j2 : j;
    }

    /* renamed from: c */
    public static final short m11073c(short s, short s2) {
        return s < s2 ? s2 : s;
    }

    /* renamed from: d */
    public static final byte m11072d(byte b, byte b2) {
        return b > b2 ? b2 : b;
    }

    /* renamed from: d */
    public static final int m11069d(int i, int i2) {
        return i > i2 ? i2 : i;
    }

    /* renamed from: d */
    public static final long m11068d(long j, long j2) {
        return j > j2 ? j2 : j;
    }

    /* renamed from: d */
    public static final short m11061d(short s, short s2) {
        return s > s2 ? s2 : s;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: a */
    private static final int m11132a(@AbstractC21186d C19448k kVar) {
        return C19455o.m11130a(kVar, (AbstractC19648e) AbstractC19648e.f60209b);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: a */
    private static final long m11127a(@AbstractC21186d C19453n nVar) {
        return C19455o.m11125a(nVar, (AbstractC19648e) AbstractC19648e.f60209b);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: a */
    private static final char m11143a(@AbstractC21186d C19436c cVar) {
        return C19455o.m11141a(cVar, (AbstractC19648e) AbstractC19648e.f60209b);
    }

    @AbstractC19148ah(m14484a = "1.3")
    /* renamed from: a */
    public static final int m11130a(@AbstractC21186d C19448k random, @AbstractC21186d AbstractC19648e random2) {
        C19563ae.m10736f(random, "$this$random");
        C19563ae.m10736f(random2, "random");
        try {
            return C19651f.m10374a(random2, random);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @AbstractC19148ah(m14484a = "1.3")
    /* renamed from: a */
    public static final long m11125a(@AbstractC21186d C19453n random, @AbstractC21186d AbstractC19648e random2) {
        C19563ae.m10736f(random, "$this$random");
        C19563ae.m10736f(random2, "random");
        try {
            return C19651f.m10373a(random2, random);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @AbstractC19148ah(m14484a = "1.3")
    /* renamed from: a */
    public static final char m11141a(@AbstractC21186d C19436c random, @AbstractC21186d AbstractC19648e random2) {
        C19563ae.m10736f(random, "$this$random");
        C19563ae.m10736f(random2, "random");
        try {
            return (char) random2.mo10391a((int) random.m11223a(), random.m11222b() + 1);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: a */
    private static final boolean m11131a(@AbstractC21186d C19448k contains, Integer num) {
        C19563ae.m10736f(contains, "$this$contains");
        return num != null && contains.m11193a(num.intValue());
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: a */
    private static final boolean m11126a(@AbstractC21186d C19453n contains, Long l) {
        C19563ae.m10736f(contains, "$this$contains");
        return l != null && contains.m11182a(l.longValue());
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19477f
    /* renamed from: a */
    private static final boolean m11142a(@AbstractC21186d C19436c contains, Character ch) {
        C19563ae.m10736f(contains, "$this$contains");
        return ch != null && contains.m11217a(ch.charValue());
    }

    @AbstractC19544e(m10785a = "intRangeContains")
    /* renamed from: a */
    public static final boolean m11140a(@AbstractC21186d AbstractC19442g<Integer> contains, byte b) {
        C19563ae.m10736f(contains, "$this$contains");
        return contains.mo11036a(Integer.valueOf(b));
    }

    @AbstractC19544e(m10785a = "longRangeContains")
    /* renamed from: b */
    public static final boolean m11098b(@AbstractC21186d AbstractC19442g<Long> contains, byte b) {
        C19563ae.m10736f(contains, "$this$contains");
        return contains.mo11036a(Long.valueOf(b));
    }

    @AbstractC19544e(m10785a = "shortRangeContains")
    /* renamed from: c */
    public static final boolean m11079c(@AbstractC21186d AbstractC19442g<Short> contains, byte b) {
        C19563ae.m10736f(contains, "$this$contains");
        return contains.mo11036a(Short.valueOf(b));
    }

    @AbstractC19199c(m14071a = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @AbstractC19544e(m10785a = "doubleRangeContains")
    /* renamed from: d */
    public static final boolean m11067d(@AbstractC21186d AbstractC19442g<Double> contains, byte b) {
        C19563ae.m10736f(contains, "$this$contains");
        return contains.mo11036a(Double.valueOf(b));
    }

    @AbstractC19199c(m14071a = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @AbstractC19544e(m10785a = "floatRangeContains")
    /* renamed from: e */
    public static final boolean m11060e(@AbstractC21186d AbstractC19442g<Float> contains, byte b) {
        C19563ae.m10736f(contains, "$this$contains");
        return contains.mo11036a(Float.valueOf(b));
    }

    @AbstractC19199c(m14071a = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @AbstractC19544e(m10785a = "intRangeContains")
    /* renamed from: a */
    public static final boolean m11139a(@AbstractC21186d AbstractC19442g<Integer> contains, double d) {
        C19563ae.m10736f(contains, "$this$contains");
        Integer b = C19455o.m11113b(d);
        if (b != null) {
            return contains.mo11036a(b);
        }
        return false;
    }

    @AbstractC19199c(m14071a = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @AbstractC19544e(m10785a = "longRangeContains")
    /* renamed from: b */
    public static final boolean m11097b(@AbstractC21186d AbstractC19442g<Long> contains, double d) {
        C19563ae.m10736f(contains, "$this$contains");
        Long c = C19455o.m11087c(d);
        if (c != null) {
            return contains.mo11036a(c);
        }
        return false;
    }

    @AbstractC19199c(m14071a = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @AbstractC19544e(m10785a = "byteRangeContains")
    /* renamed from: c */
    public static final boolean m11078c(@AbstractC21186d AbstractC19442g<Byte> contains, double d) {
        C19563ae.m10736f(contains, "$this$contains");
        Byte a = C19455o.m11166a(d);
        if (a != null) {
            return contains.mo11036a(a);
        }
        return false;
    }

    @AbstractC19199c(m14071a = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @AbstractC19544e(m10785a = "shortRangeContains")
    /* renamed from: d */
    public static final boolean m11066d(@AbstractC21186d AbstractC19442g<Short> contains, double d) {
        C19563ae.m10736f(contains, "$this$contains");
        Short d2 = C19455o.m11071d(d);
        if (d2 != null) {
            return contains.mo11036a(d2);
        }
        return false;
    }

    @AbstractC19544e(m10785a = "floatRangeContains")
    /* renamed from: e */
    public static final boolean m11059e(@AbstractC21186d AbstractC19442g<Float> contains, double d) {
        C19563ae.m10736f(contains, "$this$contains");
        return contains.mo11036a(Float.valueOf((float) d));
    }

    @AbstractC19199c(m14071a = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @AbstractC19544e(m10785a = "intRangeContains")
    /* renamed from: a */
    public static final boolean m11138a(@AbstractC21186d AbstractC19442g<Integer> contains, float f) {
        C19563ae.m10736f(contains, "$this$contains");
        Integer b = C19455o.m11111b(f);
        if (b != null) {
            return contains.mo11036a(b);
        }
        return false;
    }

    @AbstractC19199c(m14071a = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @AbstractC19544e(m10785a = "longRangeContains")
    /* renamed from: b */
    public static final boolean m11096b(@AbstractC21186d AbstractC19442g<Long> contains, float f) {
        C19563ae.m10736f(contains, "$this$contains");
        Long c = C19455o.m11085c(f);
        if (c != null) {
            return contains.mo11036a(c);
        }
        return false;
    }

    @AbstractC19199c(m14071a = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @AbstractC19544e(m10785a = "byteRangeContains")
    /* renamed from: c */
    public static final boolean m11077c(@AbstractC21186d AbstractC19442g<Byte> contains, float f) {
        C19563ae.m10736f(contains, "$this$contains");
        Byte a = C19455o.m11164a(f);
        if (a != null) {
            return contains.mo11036a(a);
        }
        return false;
    }

    @AbstractC19199c(m14071a = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @AbstractC19544e(m10785a = "shortRangeContains")
    /* renamed from: d */
    public static final boolean m11065d(@AbstractC21186d AbstractC19442g<Short> contains, float f) {
        C19563ae.m10736f(contains, "$this$contains");
        Short d = C19455o.m11070d(f);
        if (d != null) {
            return contains.mo11036a(d);
        }
        return false;
    }

    @AbstractC19544e(m10785a = "doubleRangeContains")
    /* renamed from: e */
    public static final boolean m11058e(@AbstractC21186d AbstractC19442g<Double> contains, float f) {
        C19563ae.m10736f(contains, "$this$contains");
        return contains.mo11036a(Double.valueOf(f));
    }

    @AbstractC19544e(m10785a = "longRangeContains")
    /* renamed from: a */
    public static final boolean m11137a(@AbstractC21186d AbstractC19442g<Long> contains, int i) {
        C19563ae.m10736f(contains, "$this$contains");
        return contains.mo11036a(Long.valueOf(i));
    }

    @AbstractC19544e(m10785a = "byteRangeContains")
    /* renamed from: b */
    public static final boolean m11095b(@AbstractC21186d AbstractC19442g<Byte> contains, int i) {
        C19563ae.m10736f(contains, "$this$contains");
        Byte a = C19455o.m11162a(i);
        if (a != null) {
            return contains.mo11036a(a);
        }
        return false;
    }

    @AbstractC19544e(m10785a = "shortRangeContains")
    /* renamed from: c */
    public static final boolean m11076c(@AbstractC21186d AbstractC19442g<Short> contains, int i) {
        C19563ae.m10736f(contains, "$this$contains");
        Short b = C19455o.m11109b(i);
        if (b != null) {
            return contains.mo11036a(b);
        }
        return false;
    }

    @AbstractC19199c(m14071a = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @AbstractC19544e(m10785a = "doubleRangeContains")
    /* renamed from: d */
    public static final boolean m11064d(@AbstractC21186d AbstractC19442g<Double> contains, int i) {
        C19563ae.m10736f(contains, "$this$contains");
        return contains.mo11036a(Double.valueOf(i));
    }

    @AbstractC19199c(m14071a = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @AbstractC19544e(m10785a = "floatRangeContains")
    /* renamed from: e */
    public static final boolean m11057e(@AbstractC21186d AbstractC19442g<Float> contains, int i) {
        C19563ae.m10736f(contains, "$this$contains");
        return contains.mo11036a(Float.valueOf(i));
    }

    @AbstractC19544e(m10785a = "intRangeContains")
    /* renamed from: a */
    public static final boolean m11136a(@AbstractC21186d AbstractC19442g<Integer> contains, long j) {
        C19563ae.m10736f(contains, "$this$contains");
        Integer b = C19455o.m11104b(j);
        if (b != null) {
            return contains.mo11036a(b);
        }
        return false;
    }

    @AbstractC19544e(m10785a = "byteRangeContains")
    /* renamed from: b */
    public static final boolean m11094b(@AbstractC21186d AbstractC19442g<Byte> contains, long j) {
        C19563ae.m10736f(contains, "$this$contains");
        Byte a = C19455o.m11155a(j);
        if (a != null) {
            return contains.mo11036a(a);
        }
        return false;
    }

    @AbstractC19544e(m10785a = "shortRangeContains")
    /* renamed from: c */
    public static final boolean m11075c(@AbstractC21186d AbstractC19442g<Short> contains, long j) {
        C19563ae.m10736f(contains, "$this$contains");
        Short c = C19455o.m11082c(j);
        if (c != null) {
            return contains.mo11036a(c);
        }
        return false;
    }

    @AbstractC19199c(m14071a = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @AbstractC19544e(m10785a = "doubleRangeContains")
    /* renamed from: d */
    public static final boolean m11063d(@AbstractC21186d AbstractC19442g<Double> contains, long j) {
        C19563ae.m10736f(contains, "$this$contains");
        return contains.mo11036a(Double.valueOf(j));
    }

    @AbstractC19199c(m14071a = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @AbstractC19544e(m10785a = "floatRangeContains")
    /* renamed from: e */
    public static final boolean m11056e(@AbstractC21186d AbstractC19442g<Float> contains, long j) {
        C19563ae.m10736f(contains, "$this$contains");
        return contains.mo11036a(Float.valueOf((float) j));
    }

    @AbstractC19544e(m10785a = "intRangeContains")
    /* renamed from: a */
    public static final boolean m11135a(@AbstractC21186d AbstractC19442g<Integer> contains, short s) {
        C19563ae.m10736f(contains, "$this$contains");
        return contains.mo11036a(Integer.valueOf(s));
    }

    @AbstractC19544e(m10785a = "longRangeContains")
    /* renamed from: b */
    public static final boolean m11093b(@AbstractC21186d AbstractC19442g<Long> contains, short s) {
        C19563ae.m10736f(contains, "$this$contains");
        return contains.mo11036a(Long.valueOf(s));
    }

    @AbstractC19544e(m10785a = "byteRangeContains")
    /* renamed from: c */
    public static final boolean m11074c(@AbstractC21186d AbstractC19442g<Byte> contains, short s) {
        C19563ae.m10736f(contains, "$this$contains");
        Byte a = C19455o.m11124a(s);
        if (a != null) {
            return contains.mo11036a(a);
        }
        return false;
    }

    @AbstractC19199c(m14071a = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @AbstractC19544e(m10785a = "doubleRangeContains")
    /* renamed from: d */
    public static final boolean m11062d(@AbstractC21186d AbstractC19442g<Double> contains, short s) {
        C19563ae.m10736f(contains, "$this$contains");
        return contains.mo11036a(Double.valueOf(s));
    }

    @AbstractC19199c(m14071a = "This `contains` operation mixing integer and floating point arguments has ambiguous semantics and is going to be removed.")
    @AbstractC19544e(m10785a = "floatRangeContains")
    /* renamed from: e */
    public static final boolean m11055e(@AbstractC21186d AbstractC19442g<Float> contains, short s) {
        C19563ae.m10736f(contains, "$this$contains");
        return contains.mo11036a(Float.valueOf(s));
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final C19445i m11161a(int i, byte b) {
        return C19445i.f60000a.m11195a(i, b, -1);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final C19450l m11154a(long j, byte b) {
        return C19450l.f60010a.m11184a(j, b, -1L);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final C19445i m11172a(byte b, byte b2) {
        return C19445i.f60000a.m11195a(b, b2, -1);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final C19445i m11123a(short s, byte b) {
        return C19445i.f60000a.m11195a(s, b, -1);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final C19433a m11167a(char c, char c2) {
        return C19433a.f59984a.m11219a(c, c2, -1);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final C19445i m11160a(int i, int i2) {
        return C19445i.f60000a.m11195a(i, i2, -1);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final C19450l m11153a(long j, int i) {
        return C19450l.f60010a.m11184a(j, i, -1L);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final C19445i m11170a(byte b, int i) {
        return C19445i.f60000a.m11195a(b, i, -1);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final C19445i m11122a(short s, int i) {
        return C19445i.f60000a.m11195a(s, i, -1);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final C19450l m11158a(int i, long j) {
        return C19450l.f60010a.m11184a(i, j, -1L);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final C19450l m11152a(long j, long j2) {
        return C19450l.f60010a.m11184a(j, j2, -1L);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final C19450l m11169a(byte b, long j) {
        return C19450l.f60010a.m11184a(b, j, -1L);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final C19450l m11121a(short s, long j) {
        return C19450l.f60010a.m11184a(s, j, -1L);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final C19445i m11156a(int i, short s) {
        return C19445i.f60000a.m11195a(i, s, -1);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final C19450l m11149a(long j, short s) {
        return C19450l.f60010a.m11184a(j, s, -1L);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final C19445i m11168a(byte b, short s) {
        return C19445i.f60000a.m11195a(b, s, -1);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final C19445i m11120a(short s, short s2) {
        return C19445i.f60000a.m11195a(s, s2, -1);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final C19445i m11134a(@AbstractC21186d C19445i reversed) {
        C19563ae.m10736f(reversed, "$this$reversed");
        return C19445i.f60000a.m11195a(reversed.m11198b(), reversed.m11199a(), -reversed.m11197c());
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final C19450l m11129a(@AbstractC21186d C19450l reversed) {
        C19563ae.m10736f(reversed, "$this$reversed");
        return C19450l.f60010a.m11184a(reversed.m11187b(), reversed.m11188a(), -reversed.m11186c());
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final C19433a m11145a(@AbstractC21186d C19433a reversed) {
        C19563ae.m10736f(reversed, "$this$reversed");
        return C19433a.f59984a.m11219a(reversed.m11222b(), reversed.m11223a(), -reversed.m11221c());
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final C19445i m11133a(@AbstractC21186d C19445i step, int i) {
        C19563ae.m10736f(step, "$this$step");
        C19455o.m11173a(i > 0, Integer.valueOf(i));
        C19445i.C19446a aVar = C19445i.f60000a;
        int a = step.m11199a();
        int b = step.m11198b();
        if (step.m11197c() <= 0) {
            i = -i;
        }
        return aVar.m11195a(a, b, i);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final C19450l m11128a(@AbstractC21186d C19450l step, long j) {
        C19563ae.m10736f(step, "$this$step");
        C19455o.m11173a(j > 0, Long.valueOf(j));
        C19450l.C19451a aVar = C19450l.f60010a;
        long a = step.m11188a();
        long b = step.m11187b();
        if (step.m11186c() <= 0) {
            j = -j;
        }
        return aVar.m11184a(a, b, j);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final C19433a m11144a(@AbstractC21186d C19433a step, int i) {
        C19563ae.m10736f(step, "$this$step");
        C19455o.m11173a(i > 0, Integer.valueOf(i));
        C19433a.C19434a aVar = C19433a.f59984a;
        char a = step.m11223a();
        char b = step.m11222b();
        if (step.m11221c() <= 0) {
            i = -i;
        }
        return aVar.m11219a(a, b, i);
    }

    @AbstractC21187e
    /* renamed from: a */
    public static final Byte m11162a(int i) {
        if (-128 <= i && 127 >= i) {
            return Byte.valueOf((byte) i);
        }
        return null;
    }

    @AbstractC21187e
    /* renamed from: a */
    public static final Byte m11155a(long j) {
        long j2 = 127;
        if (-128 <= j && j2 >= j) {
            return Byte.valueOf((byte) j);
        }
        return null;
    }

    @AbstractC21187e
    /* renamed from: a */
    public static final Byte m11124a(short s) {
        short s2 = (short) 127;
        if (((short) (-128)) <= s && s2 >= s) {
            return Byte.valueOf((byte) s);
        }
        return null;
    }

    @AbstractC21187e
    /* renamed from: a */
    public static final Byte m11166a(double d) {
        double d2 = 127;
        if (d < -128 || d > d2) {
            return null;
        }
        return Byte.valueOf((byte) d);
    }

    @AbstractC21187e
    /* renamed from: a */
    public static final Byte m11164a(float f) {
        float f2 = 127;
        if (f < -128 || f > f2) {
            return null;
        }
        return Byte.valueOf((byte) f);
    }

    @AbstractC21187e
    /* renamed from: b */
    public static final Integer m11104b(long j) {
        long j2 = Integer.MAX_VALUE;
        if (Integer.MIN_VALUE <= j && j2 >= j) {
            return Integer.valueOf((int) j);
        }
        return null;
    }

    @AbstractC21187e
    /* renamed from: b */
    public static final Integer m11113b(double d) {
        double d2 = Integer.MAX_VALUE;
        if (d < Integer.MIN_VALUE || d > d2) {
            return null;
        }
        return Integer.valueOf((int) d);
    }

    @AbstractC21187e
    /* renamed from: b */
    public static final Integer m11111b(float f) {
        float f2 = Integer.MAX_VALUE;
        if (f < Integer.MIN_VALUE || f > f2) {
            return null;
        }
        return Integer.valueOf((int) f);
    }

    @AbstractC21187e
    /* renamed from: c */
    public static final Long m11087c(double d) {
        double d2 = Long.MAX_VALUE;
        if (d < Long.MIN_VALUE || d > d2) {
            return null;
        }
        return Long.valueOf((long) d);
    }

    @AbstractC21187e
    /* renamed from: c */
    public static final Long m11085c(float f) {
        float f2 = (float) Long.MAX_VALUE;
        if (f < ((float) Long.MIN_VALUE) || f > f2) {
            return null;
        }
        return Long.valueOf(f);
    }

    @AbstractC21187e
    /* renamed from: b */
    public static final Short m11109b(int i) {
        if (-32768 <= i && 32767 >= i) {
            return Short.valueOf((short) i);
        }
        return null;
    }

    @AbstractC21187e
    /* renamed from: c */
    public static final Short m11082c(long j) {
        long j2 = 32767;
        if (-32768 <= j && j2 >= j) {
            return Short.valueOf((short) j);
        }
        return null;
    }

    @AbstractC21187e
    /* renamed from: d */
    public static final Short m11071d(double d) {
        double d2 = 32767;
        if (d < -32768 || d > d2) {
            return null;
        }
        return Short.valueOf((short) d);
    }

    @AbstractC21187e
    /* renamed from: d */
    public static final Short m11070d(float f) {
        float f2 = 32767;
        if (f < -32768 || f > f2) {
            return null;
        }
        return Short.valueOf((short) f);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final C19448k m11108b(int i, byte b) {
        return new C19448k(i, b - 1);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final C19453n m11103b(long j, byte b) {
        return new C19453n(j, b - 1);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final C19448k m11118b(byte b, byte b2) {
        return new C19448k(b, b2 - 1);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final C19448k m11092b(short s, byte b) {
        return new C19448k(s, b - 1);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final C19436c m11114b(char c, char c2) {
        if (c2 <= 0) {
            return C19436c.f59992b.m11213a();
        }
        return new C19436c(c, (char) (c2 - 1));
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final C19448k m11107b(int i, int i2) {
        if (i2 <= Integer.MIN_VALUE) {
            return C19448k.f60008b.m11189a();
        }
        return new C19448k(i, i2 - 1);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final C19453n m11102b(long j, int i) {
        return new C19453n(j, i - 1);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final C19448k m11117b(byte b, int i) {
        if (i <= Integer.MIN_VALUE) {
            return C19448k.f60008b.m11189a();
        }
        return new C19448k(b, i - 1);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final C19448k m11091b(short s, int i) {
        if (i <= Integer.MIN_VALUE) {
            return C19448k.f60008b.m11189a();
        }
        return new C19448k(s, i - 1);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final C19453n m11106b(int i, long j) {
        if (j <= Long.MIN_VALUE) {
            return C19453n.f60018b.m11178a();
        }
        return new C19453n(i, j - 1);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final C19453n m11101b(long j, long j2) {
        if (j2 <= Long.MIN_VALUE) {
            return C19453n.f60018b.m11178a();
        }
        return new C19453n(j, j2 - 1);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final C19453n m11116b(byte b, long j) {
        if (j <= Long.MIN_VALUE) {
            return C19453n.f60018b.m11178a();
        }
        return new C19453n(b, j - 1);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final C19453n m11090b(short s, long j) {
        if (j <= Long.MIN_VALUE) {
            return C19453n.f60018b.m11178a();
        }
        return new C19453n(s, j - 1);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final C19448k m11105b(int i, short s) {
        return new C19448k(i, s - 1);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final C19453n m11100b(long j, short s) {
        return new C19453n(j, s - 1);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final C19448k m11115b(byte b, short s) {
        return new C19448k(b, s - 1);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final C19448k m11089b(short s, short s2) {
        return new C19448k(s, s2 - 1);
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final <T extends Comparable<? super T>> T m11099b(@AbstractC21186d T coerceAtLeast, @AbstractC21186d T minimumValue) {
        C19563ae.m10736f(coerceAtLeast, "$this$coerceAtLeast");
        C19563ae.m10736f(minimumValue, "minimumValue");
        return coerceAtLeast.compareTo(minimumValue) < 0 ? minimumValue : coerceAtLeast;
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final <T extends Comparable<? super T>> T m11080c(@AbstractC21186d T coerceAtMost, @AbstractC21186d T maximumValue) {
        C19563ae.m10736f(coerceAtMost, "$this$coerceAtMost");
        C19563ae.m10736f(maximumValue, "maximumValue");
        return coerceAtMost.compareTo(maximumValue) > 0 ? maximumValue : coerceAtMost;
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T extends Comparable<? super T>> T m11148a(@AbstractC21186d T coerceIn, @AbstractC21187e T t, @AbstractC21187e T t2) {
        C19563ae.m10736f(coerceIn, "$this$coerceIn");
        if (t == null || t2 == null) {
            if (t != null && coerceIn.compareTo(t) < 0) {
                return t;
            }
            if (t2 != null && coerceIn.compareTo(t2) > 0) {
                return t2;
            }
        } else if (t.compareTo(t2) > 0) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + t2 + " is less than minimum " + t + '.');
        } else if (coerceIn.compareTo(t) < 0) {
            return t;
        } else {
            if (coerceIn.compareTo(t2) > 0) {
                return t2;
            }
        }
        return coerceIn;
    }

    /* renamed from: a */
    public static final byte m11171a(byte b, byte b2, byte b3) {
        if (b2 <= b3) {
            return b < b2 ? b2 : b > b3 ? b3 : b;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((int) b3) + " is less than minimum " + ((int) b2) + '.');
    }

    /* renamed from: a */
    public static final short m11119a(short s, short s2, short s3) {
        if (s2 <= s3) {
            return s < s2 ? s2 : s > s3 ? s3 : s;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + ((int) s3) + " is less than minimum " + ((int) s2) + '.');
    }

    /* renamed from: a */
    public static final int m11159a(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    /* renamed from: a */
    public static final long m11151a(long j, long j2, long j3) {
        if (j2 <= j3) {
            return j < j2 ? j2 : j > j3 ? j3 : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j3 + " is less than minimum " + j2 + '.');
    }

    /* renamed from: a */
    public static final float m11163a(float f, float f2, float f3) {
        if (f2 <= f3) {
            return f < f2 ? f2 : f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    /* renamed from: a */
    public static final double m11165a(double d, double d2, double d3) {
        if (d2 <= d3) {
            return d < d2 ? d2 : d > d3 ? d3 : d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d3 + " is less than minimum " + d2 + '.');
    }

    @AbstractC19148ah(m14484a = "1.1")
    @AbstractC21186d
    /* renamed from: a */
    public static final <T extends Comparable<? super T>> T m11147a(@AbstractC21186d T coerceIn, @AbstractC21186d AbstractC19440f<T> range) {
        C19563ae.m10736f(coerceIn, "$this$coerceIn");
        C19563ae.m10736f(range, "range");
        if (!range.mo11035e()) {
            return (!range.mo11204a(coerceIn, range.mo11033g()) || range.mo11204a(range.mo11033g(), coerceIn)) ? (!range.mo11204a(range.mo11031i(), coerceIn) || range.mo11204a(coerceIn, range.mo11031i())) ? coerceIn : range.mo11031i() : range.mo11033g();
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T extends Comparable<? super T>> T m11146a(@AbstractC21186d T coerceIn, @AbstractC21186d AbstractC19442g<T> range) {
        C19563ae.m10736f(coerceIn, "$this$coerceIn");
        C19563ae.m10736f(range, "range");
        if (range instanceof AbstractC19440f) {
            return (T) C19455o.m11147a((Comparable) coerceIn, (AbstractC19440f) range);
        }
        if (!range.mo11035e()) {
            return coerceIn.compareTo(range.mo11033g()) < 0 ? range.mo11033g() : coerceIn.compareTo(range.mo11031i()) > 0 ? range.mo11031i() : coerceIn;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    /* renamed from: a */
    public static final int m11157a(int i, @AbstractC21186d AbstractC19442g<Integer> range) {
        C19563ae.m10736f(range, "range");
        if (range instanceof AbstractC19440f) {
            return ((Number) C19455o.m11147a(Integer.valueOf(i), (AbstractC19440f<Integer>) range)).intValue();
        }
        if (!range.mo11035e()) {
            return i < range.mo11033g().intValue() ? range.mo11033g().intValue() : i > range.mo11031i().intValue() ? range.mo11031i().intValue() : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    /* renamed from: a */
    public static final long m11150a(long j, @AbstractC21186d AbstractC19442g<Long> range) {
        C19563ae.m10736f(range, "range");
        if (range instanceof AbstractC19440f) {
            return ((Number) C19455o.m11147a(Long.valueOf(j), (AbstractC19440f<Long>) range)).longValue();
        }
        if (!range.mo11035e()) {
            return j < range.mo11033g().longValue() ? range.mo11033g().longValue() : j > range.mo11031i().longValue() ? range.mo11031i().longValue() : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }
}
