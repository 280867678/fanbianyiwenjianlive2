package kotlinx.coroutines;

import androidx.exifinterface.media.ExifInterface;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.CoroutineContext$Key;
import kotlin.coroutines.CoroutineContext.Element;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.Job.DefaultImpls;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.LockFreeLinkedListNode.CondAddOp;
import kotlinx.coroutines.internal.OpDescriptor;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.intrinsics.CancellableKt;
import kotlinx.coroutines.intrinsics.UndispatchedKt;
import kotlinx.coroutines.selects.SelectClause0;
import kotlinx.coroutines.selects.SelectInstance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0001\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0017\u0018\u00002\u00020X2\u00020\u00172\u00030\u00012\u00030Å\u0001:\u0006Ô\u0001Õ\u0001Ö\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u0005H@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u0005H@ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u001dJ\u0019\u0010!\u001a\u00020\u00012\b\u0010 \u001a\u0004\u0018\u00010\rH\u0017¢\u0006\u0004\b!\u0010\"J\u001f\u0010!\u001a\u00020\u00112\u000e\u0010 \u001a\n\u0018\u00010#j\u0004\u0018\u0001`$H\u0016¢\u0006\u0004\b!\u0010%J\u0017\u0010&\u001a\u00020\u00012\b\u0010 \u001a\u0004\u0018\u00010\r¢\u0006\u0004\b&\u0010\"J\u0019\u0010)\u001a\u00020\u00012\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b*\u0010+J\u001b\u0010,\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\b.\u0010\"J\u000f\u00100\u001a\u00020/H\u0014¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\rH\u0016¢\u0006\u0004\b2\u0010\"J!\u00105\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b5\u00106J)\u0010;\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u0002072\u0006\u00109\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b;\u0010<J\u0019\u0010=\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b=\u0010>J(\u0010C\u001a\u00020@2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010/2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\rH\b¢\u0006\u0004\bA\u0010BJ#\u0010D\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u0002072\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\bD\u0010EJ\u0019\u0010F\u001a\u0004\u0018\u0001082\u0006\u0010\u0014\u001a\u000203H\u0002¢\u0006\u0004\bF\u0010GJ\u0011\u0010H\u001a\u00060#j\u0002`$¢\u0006\u0004\bH\u0010IJ\u0013\u0010J\u001a\u00060#j\u0002`$H\u0016¢\u0006\u0004\bJ\u0010IJ\u0011\u0010M\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\bK\u0010LJ\u000f\u0010N\u001a\u0004\u0018\u00010\r¢\u0006\u0004\bN\u0010OJ'\u0010P\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0014\u001a\u0002072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0002¢\u0006\u0004\bP\u0010QJ\u0019\u0010R\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0014\u001a\u000203H\u0002¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020\u00012\u0006\u0010T\u001a\u00020\rH\u0014¢\u0006\u0004\bU\u0010\"J\u0017\u0010W\u001a\u00020\u00112\u0006\u0010T\u001a\u00020\rH\u0010¢\u0006\u0004\bV\u0010+J\u0019\u0010\\\u001a\u00020\u00112\b\u0010Y\u001a\u0004\u0018\u00010XH\u0000¢\u0006\u0004\bZ\u0010[JF\u0010e\u001a\u00020d2\u0006\u0010]\u001a\u00020\u00012\u0006\u0010^\u001a\u00020\u00012'\u0010c\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b`\u0012\b\ba\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00110_j\u0002`b¢\u0006\u0004\be\u0010fJ6\u0010e\u001a\u00020d2'\u0010c\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b`\u0012\b\ba\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00110_j\u0002`b¢\u0006\u0004\be\u0010gJ\u0013\u0010h\u001a\u00020\u0011H@ø\u0001\u0000¢\u0006\u0004\bh\u0010\u001dJ\u000f\u0010i\u001a\u00020\u0001H\u0002¢\u0006\u0004\bi\u0010jJ\u0013\u0010k\u001a\u00020\u0011H@ø\u0001\u0000¢\u0006\u0004\bk\u0010\u001dJ&\u0010n\u001a\u00020m2\u0014\u0010l\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00110_H\b¢\u0006\u0004\bn\u0010oJ\u001b\u0010p\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\bp\u0010-J\u0019\u0010r\u001a\u00020\u00012\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\bq\u0010(J\u001b\u0010t\u001a\u0004\u0018\u00010\u00052\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\bs\u0010-JD\u0010u\u001a\u0006\u0012\u0002\b\u00030\t2'\u0010c\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b`\u0012\b\ba\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\u00110_j\u0002`b2\u0006\u0010]\u001a\u00020\u0001H\u0002¢\u0006\u0004\bu\u0010vJ\u000f\u0010x\u001a\u00020/H\u0010¢\u0006\u0004\bw\u00101J\u001f\u0010y\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\by\u0010zJ2\u0010|\u001a\u00020\u0011\"\u000e\b\u0000\u0010{\u0018\u0001*\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\b\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\rH\b¢\u0006\u0004\b|\u0010zJ\u0019\u0010]\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b]\u0010+J\u0019\u0010}\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b}\u0010\u0016J\u0010\u0010\u0001\u001a\u00020\u0011H\u0010¢\u0006\u0004\b~\u0010J\u001a\u0010\u0001\u001a\u00020\u00112\b\u0010\u0001\u001a\u00030\u0001¢\u0006\u0006\b\u0001\u0010\u0001J\u001b\u0010\u0001\u001a\u00020\u00112\u0007\u0010\u0014\u001a\u00030\u0001H\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\u001e\u0010\u0001\u001a\u00020\u00112\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\tH\u0002¢\u0006\u0006\b\u0001\u0010\u0001JI\u0010\u0001\u001a\u00020\u0011\"\u0005\b\u0000\u0010\u00012\u000e\u0010\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u00012\u001d\u0010l\u001a\u0019\b\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00000\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050_ø\u0001\u0000¢\u0006\u0006\b\u0001\u0010\u0001JX\u0010\u0001\u001a\u00020\u0011\"\u0004\b\u0000\u0010{\"\u0005\b\u0001\u0010\u00012\u000e\u0010\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010\u00012$\u0010l\u001a \b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001H\u0000ø\u0001\u0000¢\u0006\u0006\b\u0001\u0010\u0001J\u001e\u0010\u0001\u001a\u00020\u00112\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH\u0000¢\u0006\u0006\b\u0001\u0010\u0001JX\u0010\u0001\u001a\u00020\u0011\"\u0004\b\u0000\u0010{\"\u0005\b\u0001\u0010\u00012\u000e\u0010\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010\u00012$\u0010l\u001a \b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u000b\u0012\t\u0012\u0004\u0012\u00028\u00010\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001H\u0000ø\u0001\u0000¢\u0006\u0006\b\u0001\u0010\u0001J\u000f\u0010\u0001\u001a\u00020\u0001¢\u0006\u0005\b\u0001\u0010jJ\u001d\u0010\u0001\u001a\u00030\u00012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\u001c\u0010\u0001\u001a\u00020/2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b\u0001\u0010\u0001J\u0011\u0010\u0001\u001a\u00020/H\u0007¢\u0006\u0005\b\u0001\u00101J\u0011\u0010\u0001\u001a\u00020/H\u0016¢\u0006\u0005\b\u0001\u00101J$\u0010 \u0001\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b \u0001\u0010¡\u0001J\"\u0010¢\u0001\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u0002032\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0006\b¢\u0001\u0010£\u0001J(\u0010¤\u0001\u001a\u0004\u0018\u00010\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b¤\u0001\u0010¥\u0001J&\u0010¦\u0001\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u0002032\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0006\b¦\u0001\u0010§\u0001J-\u0010¨\u0001\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u0002072\u0006\u0010\u0018\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u00010\u0005H\u0010¢\u0006\u0006\b¨\u0001\u0010©\u0001J\u0019\u0010«\u0001\u001a\u0004\u0018\u000108*\u00030ª\u0001H\u0002¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001f\u0010­\u0001\u001a\u00020\u0011*\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0005\b­\u0001\u0010zJ&\u0010®\u0001\u001a\u00060#j\u0002`$*\u00020\r2\n\b\u0002\u0010?\u001a\u0004\u0018\u00010/H\u0004¢\u0006\u0006\b®\u0001\u0010¯\u0001R\u001d\u0010³\u0001\u001a\t\u0012\u0004\u0012\u00020X0°\u00018F@\u0006¢\u0006\b\u001a\u0006\b±\u0001\u0010²\u0001R\u001a\u0010µ\u0001\u001a\u0004\u0018\u00010\r8D@\u0004X\u0004¢\u0006\u0007\u001a\u0005\b´\u0001\u0010OR\u0018\u0010·\u0001\u001a\u00020\u00018D@\u0004X\u0004¢\u0006\u0007\u001a\u0005\b¶\u0001\u0010jR\u0018\u0010¹\u0001\u001a\u00020\u00018P@\u0010X\u0004¢\u0006\u0007\u001a\u0005\b¸\u0001\u0010jR\u0018\u0010º\u0001\u001a\u00020\u00018V@\u0016X\u0004¢\u0006\u0007\u001a\u0005\bº\u0001\u0010jR\u0015\u0010»\u0001\u001a\u00020\u00018F@\u0006¢\u0006\u0007\u001a\u0005\b»\u0001\u0010jR\u0015\u0010¼\u0001\u001a\u00020\u00018F@\u0006¢\u0006\u0007\u001a\u0005\b¼\u0001\u0010jR\u0015\u0010½\u0001\u001a\u00020\u00018F@\u0006¢\u0006\u0007\u001a\u0005\b½\u0001\u0010jR\u0018\u0010¾\u0001\u001a\u00020\u00018T@\u0014X\u0004¢\u0006\u0007\u001a\u0005\b¾\u0001\u0010jR\u001b\u0010Â\u0001\u001a\u0007\u0012\u0002\b\u00030¿\u00018F@\u0006¢\u0006\b\u001a\u0006\bÀ\u0001\u0010Á\u0001R\u0018\u0010Ä\u0001\u001a\u00020\u00018P@\u0010X\u0004¢\u0006\u0007\u001a\u0005\bÃ\u0001\u0010jR\u0017\u0010È\u0001\u001a\u00030Å\u00018F@\u0006¢\u0006\b\u001a\u0006\bÆ\u0001\u0010Ç\u0001R.\u0010Î\u0001\u001a\u0004\u0018\u00010\u00192\t\u0010É\u0001\u001a\u0004\u0018\u00010\u00198@@@X\u000e¢\u0006\u0010\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00058@@\u0000X\u0004¢\u0006\u0007\u001a\u0005\bÏ\u0001\u0010LR \u0010Ñ\u0001\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010\u00058B@\u0002X\u0004¢\u0006\u0007\u001a\u0005\bÐ\u0001\u0010>R\u001d\u0010Ò\u0001\u001a\u00020\u0001*\u0002038B@\u0002X\u0004¢\u0006\b\u001a\u0006\bÒ\u0001\u0010Ó\u0001\u0002\u0004\n\u0002\b\u0019¨\u0006×\u0001"}, d2 = {"Lkotlinx/coroutines/JobSupport;", "", "active", "<init>", "(Z)V", "", "expect", "Lkotlinx/coroutines/NodeList;", "list", "Lkotlinx/coroutines/JobNode;", "node", "addLastAtomic", "(Ljava/lang/Object;Lkotlinx/coroutines/NodeList;Lkotlinx/coroutines/JobNode;)Z", "", "rootCause", "", "exceptions", "", "addSuppressedExceptions", "(Ljava/lang/Throwable;Ljava/util/List;)V", "state", "afterCompletion", "(Ljava/lang/Object;)V", "Lkotlinx/coroutines/ChildJob;", "child", "Lkotlinx/coroutines/ChildHandle;", "attachChild", "(Lkotlinx/coroutines/ChildJob;)Lkotlinx/coroutines/ChildHandle;", "awaitInternal$kotlinx_coroutines_core", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitInternal", "awaitSuspend", "cause", "cancel", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "(Ljava/util/concurrent/CancellationException;)V", "cancelCoroutine", "cancelImpl$kotlinx_coroutines_core", "(Ljava/lang/Object;)Z", "cancelImpl", "cancelInternal", "(Ljava/lang/Throwable;)V", "cancelMakeCompleting", "(Ljava/lang/Object;)Ljava/lang/Object;", "cancelParent", "", "cancellationExceptionMessage", "()Ljava/lang/String;", "childCancelled", "Lkotlinx/coroutines/Incomplete;", "update", "completeStateFinalization", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;)V", "Lkotlinx/coroutines/JobSupport$Finishing;", "Lkotlinx/coroutines/ChildHandleNode;", "lastChild", "proposedUpdate", "continueCompleting", "(Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)V", "createCauseException", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "message", "Lkotlinx/coroutines/JobCancellationException;", "defaultCancellationException$kotlinx_coroutines_core", "(Ljava/lang/String;Ljava/lang/Throwable;)Lkotlinx/coroutines/JobCancellationException;", "defaultCancellationException", "finalizeFinishingState", "(Lkotlinx/coroutines/JobSupport$Finishing;Ljava/lang/Object;)Ljava/lang/Object;", "firstChild", "(Lkotlinx/coroutines/Incomplete;)Lkotlinx/coroutines/ChildHandleNode;", "getCancellationException", "()Ljava/util/concurrent/CancellationException;", "getChildJobCancellationCause", "getCompletedInternal$kotlinx_coroutines_core", "()Ljava/lang/Object;", "getCompletedInternal", "getCompletionExceptionOrNull", "()Ljava/lang/Throwable;", "getFinalRootCause", "(Lkotlinx/coroutines/JobSupport$Finishing;Ljava/util/List;)Ljava/lang/Throwable;", "getOrPromoteCancellingList", "(Lkotlinx/coroutines/Incomplete;)Lkotlinx/coroutines/NodeList;", "exception", "handleJobException", "handleOnCompletionException$kotlinx_coroutines_core", "handleOnCompletionException", "Lkotlinx/coroutines/Job;", "parent", "initParentJobInternal$kotlinx_coroutines_core", "(Lkotlinx/coroutines/Job;)V", "initParentJobInternal", "onCancelling", "invokeImmediately", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/CompletionHandler;", "handler", "Lkotlinx/coroutines/DisposableHandle;", "invokeOnCompletion", "(ZZLkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "join", "joinInternal", "()Z", "joinSuspend", "block", "", "loopOnState", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Void;", "makeCancelling", "makeCompleting$kotlinx_coroutines_core", "makeCompleting", "makeCompletingOnce$kotlinx_coroutines_core", "makeCompletingOnce", "makeNode", "(Lkotlin/jvm/functions/Function1;Z)Lkotlinx/coroutines/JobNode;", "nameString$kotlinx_coroutines_core", "nameString", "notifyCancelling", "(Lkotlinx/coroutines/NodeList;Ljava/lang/Throwable;)V", "T", "notifyHandlers", "onCompletionInternal", "onStartInternal$kotlinx_coroutines_core", "()V", "onStartInternal", "Lkotlinx/coroutines/ParentJob;", "parentJob", "parentCancelled", "(Lkotlinx/coroutines/ParentJob;)V", "Lkotlinx/coroutines/Empty;", "promoteEmptyToNodeList", "(Lkotlinx/coroutines/Empty;)V", "promoteSingleToNodeList", "(Lkotlinx/coroutines/JobNode;)V", "R", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "Lkotlin/coroutines/Continuation;", "registerSelectClause0", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function2;", "registerSelectClause1Internal$kotlinx_coroutines_core", "(Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "registerSelectClause1Internal", "removeNode$kotlinx_coroutines_core", "removeNode", "selectAwaitCompletion$kotlinx_coroutines_core", "selectAwaitCompletion", "start", "", "startInternal", "(Ljava/lang/Object;)I", "stateString", "(Ljava/lang/Object;)Ljava/lang/String;", "toDebugString", "toString", "tryFinalizeSimpleState", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;)Z", "tryMakeCancelling", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Throwable;)Z", "tryMakeCompleting", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "tryMakeCompletingSlowPath", "(Lkotlinx/coroutines/Incomplete;Ljava/lang/Object;)Ljava/lang/Object;", "tryWaitForChild", "(Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)Z", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "nextChild", "(Lkotlinx/coroutines/internal/LockFreeLinkedListNode;)Lkotlinx/coroutines/ChildHandleNode;", "notifyCompletion", "toCancellationException", "(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException;", "Lkotlin/sequences/Sequence;", "getChildren", "()Lkotlin/sequences/Sequence;", "children", "getCompletionCause", "completionCause", "getCompletionCauseHandled", "completionCauseHandled", "getHandlesException$kotlinx_coroutines_core", "handlesException", "isActive", "isCancelled", "isCompleted", "isCompletedExceptionally", "isScopedCoroutine", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "key", "getOnCancelComplete$kotlinx_coroutines_core", "onCancelComplete", "Lkotlinx/coroutines/selects/SelectClause0;", "getOnJoin", "()Lkotlinx/coroutines/selects/SelectClause0;", "onJoin", "value", "getParentHandle$kotlinx_coroutines_core", "()Lkotlinx/coroutines/ChildHandle;", "setParentHandle$kotlinx_coroutines_core", "(Lkotlinx/coroutines/ChildHandle;)V", "parentHandle", "getState$kotlinx_coroutines_core", "getExceptionOrNull", "exceptionOrNull", "isCancelling", "(Lkotlinx/coroutines/Incomplete;)Z", "AwaitContinuation", "ChildCompletion", "Finishing", "kotlinx-coroutines-core"}, k = 1, mv = {1, 1, 16})
@Deprecated(level = DeprecationLevel.ERROR, message = "This is internal API and may be removed in the future releases")
public class JobSupport implements Job, ChildJob, ParentJob, SelectClause0 {
    private static final AtomicReferenceFieldUpdater _state$FU = AtomicReferenceFieldUpdater.newUpdater(JobSupport.class, Object.class, "_state");
    private volatile Object _parentHandle;
    private volatile Object _state;

    protected void afterCompletion(@Nullable Object obj) {
    }

    @NotNull
    protected String cancellationExceptionMessage() {
        return "Job was cancelled";
    }

    public boolean getHandlesException$kotlinx_coroutines_core() {
        return true;
    }

    public boolean getOnCancelComplete$kotlinx_coroutines_core() {
        return false;
    }

    @NotNull
    public final SelectClause0 getOnJoin() {
        return this;
    }

    protected boolean handleJobException(@NotNull Throwable th) {
        return false;
    }

    protected boolean isScopedCoroutine() {
        return false;
    }

    protected void onCancelling(@Nullable Throwable th) {
    }

    protected void onCompletionInternal(@Nullable Object obj) {
    }

    public void onStartInternal$kotlinx_coroutines_core() {
    }

    public JobSupport(boolean z) {
        this._state = z ? JobSupportKt.access$getEMPTY_ACTIVE$p() : JobSupportKt.access$getEMPTY_NEW$p();
        this._parentHandle = false;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ void cancel() {
        cancel(null);
    }

    public <R> R fold(R r, @NotNull Function2<? super R, ? super Element, ? extends R> function2) {
        return DefaultImpls.fold(this, r, function2);
    }

    @Nullable
    public <E extends Element> E get(@NotNull CoroutineContext$Key<E> coroutineContext$Key) {
        return DefaultImpls.get(this, coroutineContext$Key);
    }

    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext$Key<?> coroutineContext$Key) {
        return DefaultImpls.minusKey(this, coroutineContext$Key);
    }

    @NotNull
    public CoroutineContext plus(@NotNull CoroutineContext coroutineContext) {
        return DefaultImpls.plus((Job) this, coroutineContext);
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
    public Job plus(@NotNull Job job) {
        return DefaultImpls.plus((Job) this, job);
    }

    @NotNull
    public final CoroutineContext$Key<?> getKey() {
        return Job.Key;
    }

    @Nullable
    public final ChildHandle getParentHandle$kotlinx_coroutines_core() {
        return (ChildHandle) this._parentHandle;
    }

    public final void setParentHandle$kotlinx_coroutines_core(@Nullable ChildHandle childHandle) {
        this._parentHandle = childHandle;
    }

    public final void initParentJobInternal$kotlinx_coroutines_core(@Nullable Job job) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            if ((getParentHandle$kotlinx_coroutines_core() == null ? 1 : null) == null) {
                throw new AssertionError();
            }
        }
        if (job == null) {
            setParentHandle$kotlinx_coroutines_core(NonDisposableHandle.INSTANCE);
            return;
        }
        job.start();
        job = job.attachChild(this);
        setParentHandle$kotlinx_coroutines_core(job);
        if (isCompleted()) {
            job.dispose();
            setParentHandle$kotlinx_coroutines_core(NonDisposableHandle.INSTANCE);
        }
    }

    private final Void loopOnState(Function1<Object, Unit> function1) {
        while (true) {
            function1.invoke(getState$kotlinx_coroutines_core());
        }
    }

    public boolean isActive() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        return (state$kotlinx_coroutines_core instanceof Incomplete) && ((Incomplete) state$kotlinx_coroutines_core).isActive();
    }

    public final boolean isCompleted() {
        return (getState$kotlinx_coroutines_core() instanceof Incomplete) ^ 1;
    }

    public final boolean isCancelled() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (!(state$kotlinx_coroutines_core instanceof CompletedExceptionally)) {
            if (!(state$kotlinx_coroutines_core instanceof JobSupport$Finishing) || !((JobSupport$Finishing) state$kotlinx_coroutines_core).isCancelling()) {
                return false;
            }
        }
        return true;
    }

    private final Object finalizeFinishingState(JobSupport$Finishing jobSupport$Finishing, Object obj) {
        int i = 1;
        if (DebugKt.getASSERTIONS_ENABLED()) {
            if ((getState$kotlinx_coroutines_core() == jobSupport$Finishing ? 1 : null) == null) {
                throw new AssertionError();
            }
        }
        if (DebugKt.getASSERTIONS_ENABLED()) {
            if ((jobSupport$Finishing.isSealed() ^ 1) == 0) {
                throw new AssertionError();
            }
        }
        if (DebugKt.getASSERTIONS_ENABLED()) {
            if (!jobSupport$Finishing.isCompleting()) {
                throw new AssertionError();
            }
        }
        CompletedExceptionally completedExceptionally = (CompletedExceptionally) (!(obj instanceof CompletedExceptionally) ? null : obj);
        Throwable th = completedExceptionally != null ? completedExceptionally.cause : null;
        synchronized (jobSupport$Finishing) {
            boolean isCancelling = jobSupport$Finishing.isCancelling();
            List sealLocked = jobSupport$Finishing.sealLocked(th);
            Throwable finalRootCause = getFinalRootCause(jobSupport$Finishing, sealLocked);
            if (finalRootCause != null) {
                addSuppressedExceptions(finalRootCause, sealLocked);
            }
        }
        if (finalRootCause != null) {
            if (finalRootCause != th) {
                obj = new CompletedExceptionally(finalRootCause, false, 2, null);
            }
        }
        if (finalRootCause != null) {
            if (!cancelParent(finalRootCause)) {
                if (!handleJobException(finalRootCause)) {
                    i = 0;
                }
            }
            if (i != 0) {
                if (obj != null) {
                    ((CompletedExceptionally) obj).makeHandled();
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
                }
            }
        }
        if (!isCancelling) {
            onCancelling(finalRootCause);
        }
        onCompletionInternal(obj);
        boolean compareAndSet = _state$FU.compareAndSet(this, jobSupport$Finishing, JobSupportKt.boxIncomplete(obj));
        if (DebugKt.getASSERTIONS_ENABLED()) {
            if (!compareAndSet) {
                throw new AssertionError();
            }
        }
        completeStateFinalization(jobSupport$Finishing, obj);
        return obj;
    }

    private final Throwable getFinalRootCause(JobSupport$Finishing jobSupport$Finishing, List<? extends Throwable> list) {
        Throwable th = null;
        if (!list.isEmpty()) {
            for (Object next : list) {
                if (((((Throwable) next) instanceof CancellationException) ^ 1) != 0) {
                    break;
                }
            }
            Object next2 = null;
            Throwable th2 = (Throwable) next2;
            if (th2 != null) {
                return th2;
            }
            th2 = (Throwable) list.get(null);
            if (th2 instanceof TimeoutCancellationException) {
                for (Throwable next3 : list) {
                    Object obj;
                    Throwable th3 = next3;
                    if (th3 == th2 || !(th3 instanceof TimeoutCancellationException)) {
                        obj = null;
                        continue;
                    } else {
                        obj = 1;
                        continue;
                    }
                    if (obj != null) {
                        th = next3;
                        break;
                    }
                }
                th = th;
                if (th != null) {
                    return th;
                }
            }
            return th2;
        } else if (jobSupport$Finishing.isCancelling() != null) {
            return new JobCancellationException(cancellationExceptionMessage(), null, this);
        } else {
            return null;
        }
    }

    private final void addSuppressedExceptions(Throwable th, List<? extends Throwable> list) {
        if (list.size() > 1) {
            Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(list.size()));
            Throwable unwrapImpl = !DebugKt.getRECOVER_STACK_TRACES() ? th : StackTraceRecoveryKt.unwrapImpl(th);
            for (Throwable th2 : list) {
                Throwable th22;
                if (DebugKt.getRECOVER_STACK_TRACES()) {
                    th22 = StackTraceRecoveryKt.unwrapImpl(th22);
                }
                if (!(th22 == th || th22 == unwrapImpl || (th22 instanceof CancellationException) || !newSetFromMap.add(th22))) {
                    ExceptionsKt.addSuppressed(th, th22);
                }
            }
        }
    }

    private final boolean tryFinalizeSimpleState(Incomplete incomplete, Object obj) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            Object obj2;
            if (!(incomplete instanceof Empty)) {
                if (!(incomplete instanceof JobNode)) {
                    obj2 = null;
                    if (obj2 != null) {
                        throw new AssertionError();
                    }
                }
            }
            obj2 = 1;
            if (obj2 != null) {
                throw new AssertionError();
            }
        }
        if (DebugKt.getASSERTIONS_ENABLED()) {
            if (((obj instanceof CompletedExceptionally) ^ 1) == 0) {
                throw new AssertionError();
            }
        }
        if (!_state$FU.compareAndSet(this, incomplete, JobSupportKt.boxIncomplete(obj))) {
            return false;
        }
        onCancelling(null);
        onCompletionInternal(obj);
        completeStateFinalization(incomplete, obj);
        return true;
    }

    private final void completeStateFinalization(Incomplete incomplete, Object obj) {
        DisposableHandle parentHandle$kotlinx_coroutines_core = getParentHandle$kotlinx_coroutines_core();
        if (parentHandle$kotlinx_coroutines_core != null) {
            parentHandle$kotlinx_coroutines_core.dispose();
            setParentHandle$kotlinx_coroutines_core(NonDisposableHandle.INSTANCE);
        }
        Throwable th = null;
        if (!(obj instanceof CompletedExceptionally)) {
            obj = null;
        }
        CompletedExceptionally completedExceptionally = (CompletedExceptionally) obj;
        if (completedExceptionally != null) {
            th = completedExceptionally.cause;
        }
        if ((incomplete instanceof JobNode) != null) {
            try {
                ((JobNode) incomplete).invoke(th);
                return;
            } catch (Object obj2) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Exception in completion handler ");
                stringBuilder.append(incomplete);
                stringBuilder.append(" for ");
                stringBuilder.append(this);
                handleOnCompletionException$kotlinx_coroutines_core(new CompletionHandlerException(stringBuilder.toString(), obj2));
                return;
            }
        }
        incomplete = incomplete.getList();
        if (incomplete != null) {
            notifyCompletion(incomplete, th);
        }
    }

    private final void notifyCancelling(NodeList nodeList, Throwable th) {
        onCancelling(th);
        Object next = nodeList.getNext();
        if (next != null) {
            Throwable th2 = null;
            for (LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) next; (Intrinsics.areEqual(lockFreeLinkedListNode, nodeList) ^ 1) != 0; lockFreeLinkedListNode = lockFreeLinkedListNode.getNextNode()) {
                if (lockFreeLinkedListNode instanceof JobCancellingNode) {
                    JobNode jobNode = (JobNode) lockFreeLinkedListNode;
                    try {
                        jobNode.invoke(th);
                    } catch (Throwable th3) {
                        if (th2 != null) {
                            ExceptionsKt.addSuppressed(th2, th3);
                            if (th2 != null) {
                            }
                        }
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Exception in completion handler ");
                        stringBuilder.append(jobNode);
                        stringBuilder.append(" for ");
                        stringBuilder.append(this);
                        th2 = new CompletionHandlerException(stringBuilder.toString(), th3);
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
            if (th2 != null) {
                handleOnCompletionException$kotlinx_coroutines_core(th2);
            }
            cancelParent(th);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }

    private final boolean cancelParent(Throwable th) {
        boolean z = true;
        if (isScopedCoroutine()) {
            return true;
        }
        boolean z2 = th instanceof CancellationException;
        ChildHandle parentHandle$kotlinx_coroutines_core = getParentHandle$kotlinx_coroutines_core();
        if (parentHandle$kotlinx_coroutines_core != null) {
            if (parentHandle$kotlinx_coroutines_core != NonDisposableHandle.INSTANCE) {
                if (parentHandle$kotlinx_coroutines_core.childCancelled(th) == null) {
                    if (!z2) {
                        z = false;
                    }
                }
                return z;
            }
        }
        return z2;
    }

    private final int startInternal(Object obj) {
        if (obj instanceof Empty) {
            if (((Empty) obj).isActive()) {
                return 0;
            }
            if (_state$FU.compareAndSet(this, obj, JobSupportKt.access$getEMPTY_ACTIVE$p()) == null) {
                return -1;
            }
            onStartInternal$kotlinx_coroutines_core();
            return 1;
        } else if (!(obj instanceof InactiveNodeList)) {
            return 0;
        } else {
            if (_state$FU.compareAndSet(this, obj, ((InactiveNodeList) obj).getList()) == null) {
                return -1;
            }
            onStartInternal$kotlinx_coroutines_core();
            return 1;
        }
    }

    @NotNull
    public final CancellationException getCancellationException() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        String str = "Job is still new or active: ";
        StringBuilder stringBuilder;
        StringBuilder stringBuilder2;
        if (state$kotlinx_coroutines_core instanceof JobSupport$Finishing) {
            Throwable rootCause = ((JobSupport$Finishing) state$kotlinx_coroutines_core).getRootCause();
            if (rootCause != null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(DebugStringsKt.getClassSimpleName(this));
                stringBuilder.append(" is cancelling");
                CancellationException toCancellationException = toCancellationException(rootCause, stringBuilder.toString());
                if (toCancellationException != null) {
                    return toCancellationException;
                }
            }
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str);
            stringBuilder2.append(this);
            throw new IllegalStateException(stringBuilder2.toString().toString());
        } else if (state$kotlinx_coroutines_core instanceof Incomplete) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str);
            stringBuilder2.append(this);
            throw new IllegalStateException(stringBuilder2.toString().toString());
        } else if (state$kotlinx_coroutines_core instanceof CompletedExceptionally) {
            return toCancellationException$default(this, ((CompletedExceptionally) state$kotlinx_coroutines_core).cause, null, 1, null);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(DebugStringsKt.getClassSimpleName(this));
            stringBuilder.append(" has completed normally");
            return new JobCancellationException(stringBuilder.toString(), null, this);
        }
    }

    public static /* synthetic */ CancellationException toCancellationException$default(JobSupport jobSupport, Throwable th, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = null;
            }
            return jobSupport.toCancellationException(th, str);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
    }

    @NotNull
    protected final CancellationException toCancellationException(@NotNull Throwable th, @Nullable String str) {
        CancellationException cancellationException = (CancellationException) (!(th instanceof CancellationException) ? null : th);
        if (cancellationException == null) {
            if (str == null) {
                str = cancellationExceptionMessage();
            }
            cancellationException = new JobCancellationException(str, th, this);
        }
        return cancellationException;
    }

    @Nullable
    protected final Throwable getCompletionCause() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        String str = "Job is still new or active: ";
        StringBuilder stringBuilder;
        if (state$kotlinx_coroutines_core instanceof JobSupport$Finishing) {
            Throwable rootCause = ((JobSupport$Finishing) state$kotlinx_coroutines_core).getRootCause();
            if (rootCause != null) {
                return rootCause;
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(this);
            throw new IllegalStateException(stringBuilder.toString().toString());
        } else if (!(state$kotlinx_coroutines_core instanceof Incomplete)) {
            return state$kotlinx_coroutines_core instanceof CompletedExceptionally ? ((CompletedExceptionally) state$kotlinx_coroutines_core).cause : null;
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(this);
            throw new IllegalStateException(stringBuilder.toString().toString());
        }
    }

    protected final boolean getCompletionCauseHandled() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        return (state$kotlinx_coroutines_core instanceof CompletedExceptionally) && ((CompletedExceptionally) state$kotlinx_coroutines_core).getHandled();
    }

    @NotNull
    public final DisposableHandle invokeOnCompletion(@NotNull Function1<? super Throwable, Unit> function1) {
        return invokeOnCompletion(false, true, function1);
    }

    private final JobNode<?> makeNode(Function1<? super Throwable, Unit> function1, boolean z) {
        Object obj = 1;
        Function1<? super Throwable, Unit> function12 = null;
        if (z) {
            if (function1 instanceof JobCancellingNode) {
                function12 = function1;
            }
            JobCancellingNode jobCancellingNode = (JobCancellingNode) function12;
            if (jobCancellingNode != null) {
                if (DebugKt.getASSERTIONS_ENABLED()) {
                    if (jobCancellingNode.job != this) {
                        obj = null;
                    }
                    if (obj == null) {
                        throw new AssertionError();
                    }
                }
                if (jobCancellingNode != null) {
                    return jobCancellingNode;
                }
            }
            return new InvokeOnCancelling(this, function1);
        }
        if (function1 instanceof JobNode) {
            function12 = function1;
        }
        JobNode<?> jobNode = (JobNode) function12;
        if (jobNode != null) {
            if (DebugKt.getASSERTIONS_ENABLED()) {
                if (jobNode.job != this || (jobNode instanceof JobCancellingNode)) {
                    obj = null;
                }
                if (obj == null) {
                    throw new AssertionError();
                }
            }
            if (jobNode != null) {
                return jobNode;
            }
        }
        return new InvokeOnCompletion(this, function1);
    }

    private final void promoteEmptyToNodeList(Empty empty) {
        Object nodeList = new NodeList();
        if (!empty.isActive()) {
            nodeList = new InactiveNodeList(nodeList);
        }
        _state$FU.compareAndSet(this, empty, nodeList);
    }

    private final void promoteSingleToNodeList(JobNode<?> jobNode) {
        jobNode.addOneIfEmpty(new NodeList());
        _state$FU.compareAndSet(this, jobNode, jobNode.getNextNode());
    }

    @Nullable
    public final Object join(@NotNull Continuation<? super Unit> continuation) {
        if (joinInternal()) {
            continuation = joinSuspend(continuation);
            return continuation == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? continuation : Unit.INSTANCE;
        } else {
            YieldKt.checkCompletion(continuation.getContext());
            return Unit.INSTANCE;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Added since 1.2.0 for binary compatibility with versions <= 1.1.x")
    public /* synthetic */ boolean cancel(@Nullable Throwable th) {
        if (th != null) {
            th = toCancellationException$default(this, th, null, 1, null);
            if (th != null) {
                cancelInternal(th);
                return true;
            }
        }
        th = new JobCancellationException(cancellationExceptionMessage(), null, this);
        cancelInternal(th);
        return true;
    }

    public void cancelInternal(@NotNull Throwable th) {
        cancelImpl$kotlinx_coroutines_core(th);
    }

    public final void parentCancelled(@NotNull ParentJob parentJob) {
        cancelImpl$kotlinx_coroutines_core(parentJob);
    }

    public boolean childCancelled(@NotNull Throwable th) {
        boolean z = true;
        if (th instanceof CancellationException) {
            return true;
        }
        if (cancelImpl$kotlinx_coroutines_core(th) == null || getHandlesException$kotlinx_coroutines_core() == null) {
            z = false;
        }
        return z;
    }

    public final boolean cancelCoroutine(@Nullable Throwable th) {
        return cancelImpl$kotlinx_coroutines_core(th);
    }

    public final boolean cancelImpl$kotlinx_coroutines_core(@Nullable Object obj) {
        Object access$getCOMPLETING_ALREADY$p = JobSupportKt.access$getCOMPLETING_ALREADY$p();
        boolean z = true;
        if (getOnCancelComplete$kotlinx_coroutines_core()) {
            access$getCOMPLETING_ALREADY$p = cancelMakeCompleting(obj);
            if (access$getCOMPLETING_ALREADY$p == JobSupportKt.COMPLETING_WAITING_CHILDREN) {
                return true;
            }
        }
        if (access$getCOMPLETING_ALREADY$p == JobSupportKt.access$getCOMPLETING_ALREADY$p()) {
            access$getCOMPLETING_ALREADY$p = makeCancelling(obj);
        }
        if (access$getCOMPLETING_ALREADY$p != JobSupportKt.access$getCOMPLETING_ALREADY$p()) {
            if (access$getCOMPLETING_ALREADY$p != JobSupportKt.COMPLETING_WAITING_CHILDREN) {
                if (access$getCOMPLETING_ALREADY$p == JobSupportKt.access$getTOO_LATE_TO_CANCEL$p()) {
                    z = false;
                } else {
                    afterCompletion(access$getCOMPLETING_ALREADY$p);
                }
            }
        }
        return z;
    }

    @NotNull
    public final JobCancellationException defaultCancellationException$kotlinx_coroutines_core(@Nullable String str, @Nullable Throwable th) {
        if (str == null) {
            str = cancellationExceptionMessage();
        }
        return new JobCancellationException(str, th, this);
    }

    @NotNull
    public CancellationException getChildJobCancellationCause() {
        Throwable rootCause;
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        Throwable th = null;
        if (state$kotlinx_coroutines_core instanceof JobSupport$Finishing) {
            rootCause = ((JobSupport$Finishing) state$kotlinx_coroutines_core).getRootCause();
        } else if (state$kotlinx_coroutines_core instanceof CompletedExceptionally) {
            rootCause = ((CompletedExceptionally) state$kotlinx_coroutines_core).cause;
        } else if (state$kotlinx_coroutines_core instanceof Incomplete) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot be cancelling child in this state: ");
            stringBuilder.append(state$kotlinx_coroutines_core);
            throw new IllegalStateException(stringBuilder.toString().toString());
        } else {
            rootCause = null;
        }
        if (rootCause instanceof CancellationException) {
            th = rootCause;
        }
        CancellationException cancellationException = (CancellationException) th;
        if (cancellationException != null) {
            return cancellationException;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Parent job is ");
        stringBuilder2.append(stateString(state$kotlinx_coroutines_core));
        return new JobCancellationException(stringBuilder2.toString(), rootCause, this);
    }

    private final Throwable createCauseException(Object obj) {
        boolean z;
        if (obj != null) {
            z = obj instanceof Throwable;
        } else {
            z = true;
        }
        if (z) {
            if (obj != null) {
                return (Throwable) obj;
            }
            return new JobCancellationException(cancellationExceptionMessage(), null, this);
        } else if (obj != null) {
            return ((ParentJob) obj).getChildJobCancellationCause();
        } else {
            throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        }
    }

    private final NodeList getOrPromoteCancellingList(Incomplete incomplete) {
        NodeList list = incomplete.getList();
        if (list != null) {
            return list;
        }
        if (incomplete instanceof Empty) {
            return new NodeList();
        }
        if (incomplete instanceof JobNode) {
            promoteSingleToNodeList((JobNode) incomplete);
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("State should have list: ");
        stringBuilder.append(incomplete);
        throw new IllegalStateException(stringBuilder.toString().toString());
    }

    private final boolean tryMakeCancelling(Incomplete incomplete, Throwable th) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            if (((incomplete instanceof JobSupport$Finishing) ^ 1) == 0) {
                throw new AssertionError();
            }
        }
        if (DebugKt.getASSERTIONS_ENABLED()) {
            if (!incomplete.isActive()) {
                throw new AssertionError();
            }
        }
        NodeList orPromoteCancellingList = getOrPromoteCancellingList(incomplete);
        if (orPromoteCancellingList == null) {
            return false;
        }
        if (_state$FU.compareAndSet(this, incomplete, new JobSupport$Finishing(orPromoteCancellingList, false, th)) == null) {
            return false;
        }
        notifyCancelling(orPromoteCancellingList, th);
        return true;
    }

    private final Object tryMakeCompleting(Object obj, Object obj2) {
        if (!(obj instanceof Incomplete)) {
            return JobSupportKt.access$getCOMPLETING_ALREADY$p();
        }
        if ((!(obj instanceof Empty) && !(obj instanceof JobNode)) || (obj instanceof ChildHandleNode) || (obj2 instanceof CompletedExceptionally)) {
            return tryMakeCompletingSlowPath((Incomplete) obj, obj2);
        }
        if (tryFinalizeSimpleState((Incomplete) obj, obj2) != null) {
            return obj2;
        }
        return JobSupportKt.access$getCOMPLETING_RETRY$p();
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.Object tryMakeCompletingSlowPath(kotlinx.coroutines.Incomplete r7, java.lang.Object r8) {
        /*
        r6 = this;
        r0 = r6.getOrPromoteCancellingList(r7);
        if (r0 == 0) goto L_0x0089;
    L_0x0006:
        r1 = r7 instanceof kotlinx.coroutines.JobSupport$Finishing;
        r2 = 0;
        if (r1 != 0) goto L_0x000d;
    L_0x000b:
        r1 = r2;
        goto L_0x000e;
    L_0x000d:
        r1 = r7;
    L_0x000e:
        r1 = (kotlinx.coroutines.JobSupport$Finishing) r1;
        if (r1 == 0) goto L_0x0013;
    L_0x0012:
        goto L_0x0019;
    L_0x0013:
        r1 = new kotlinx.coroutines.JobSupport$Finishing;
        r3 = 0;
        r1.<init>(r0, r3, r2);
    L_0x0019:
        monitor-enter(r1);
        r3 = r1.isCompleting();	 Catch:{ all -> 0x0086 }
        if (r3 == 0) goto L_0x0026;
    L_0x0020:
        r7 = kotlinx.coroutines.JobSupportKt.access$getCOMPLETING_ALREADY$p();	 Catch:{ all -> 0x0086 }
        monitor-exit(r1);
        return r7;
    L_0x0026:
        r3 = 1;
        r1.setCompleting(r3);	 Catch:{ all -> 0x0086 }
        if (r1 == r7) goto L_0x003a;
    L_0x002c:
        r4 = _state$FU;	 Catch:{ all -> 0x0086 }
        r4 = r4.compareAndSet(r6, r7, r1);	 Catch:{ all -> 0x0086 }
        if (r4 != 0) goto L_0x003a;
    L_0x0034:
        r7 = kotlinx.coroutines.JobSupportKt.access$getCOMPLETING_RETRY$p();	 Catch:{ all -> 0x0086 }
        monitor-exit(r1);
        return r7;
    L_0x003a:
        r4 = kotlinx.coroutines.DebugKt.getASSERTIONS_ENABLED();	 Catch:{ all -> 0x0086 }
        if (r4 == 0) goto L_0x004e;
    L_0x0040:
        r4 = r1.isSealed();	 Catch:{ all -> 0x0086 }
        r4 = r4 ^ r3;
        if (r4 == 0) goto L_0x0048;
    L_0x0047:
        goto L_0x004e;
    L_0x0048:
        r7 = new java.lang.AssertionError;	 Catch:{ all -> 0x0086 }
        r7.<init>();	 Catch:{ all -> 0x0086 }
        throw r7;	 Catch:{ all -> 0x0086 }
    L_0x004e:
        r4 = r1.isCancelling();	 Catch:{ all -> 0x0086 }
        r5 = r8 instanceof kotlinx.coroutines.CompletedExceptionally;	 Catch:{ all -> 0x0086 }
        if (r5 != 0) goto L_0x0058;
    L_0x0056:
        r5 = r2;
        goto L_0x0059;
    L_0x0058:
        r5 = r8;
    L_0x0059:
        r5 = (kotlinx.coroutines.CompletedExceptionally) r5;	 Catch:{ all -> 0x0086 }
        if (r5 == 0) goto L_0x0062;
    L_0x005d:
        r5 = r5.cause;	 Catch:{ all -> 0x0086 }
        r1.addExceptionLocked(r5);	 Catch:{ all -> 0x0086 }
    L_0x0062:
        r5 = r1.getRootCause();	 Catch:{ all -> 0x0086 }
        r3 = r3 ^ r4;
        if (r3 == 0) goto L_0x006a;
    L_0x0069:
        r2 = r5;
    L_0x006a:
        r3 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x0086 }
        monitor-exit(r1);
        if (r2 == 0) goto L_0x0072;
    L_0x006f:
        r6.notifyCancelling(r0, r2);
    L_0x0072:
        r7 = r6.firstChild(r7);
        if (r7 == 0) goto L_0x0081;
    L_0x0078:
        r7 = r6.tryWaitForChild(r1, r7, r8);
        if (r7 == 0) goto L_0x0081;
    L_0x007e:
        r7 = kotlinx.coroutines.JobSupportKt.COMPLETING_WAITING_CHILDREN;
        return r7;
    L_0x0081:
        r7 = r6.finalizeFinishingState(r1, r8);
        return r7;
    L_0x0086:
        r7 = move-exception;
        monitor-exit(r1);
        throw r7;
    L_0x0089:
        r7 = kotlinx.coroutines.JobSupportKt.access$getCOMPLETING_RETRY$p();
        return r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobSupport.tryMakeCompletingSlowPath(kotlinx.coroutines.Incomplete, java.lang.Object):java.lang.Object");
    }

    private final Throwable getExceptionOrNull(@Nullable Object obj) {
        if (!(obj instanceof CompletedExceptionally)) {
            obj = null;
        }
        CompletedExceptionally completedExceptionally = (CompletedExceptionally) obj;
        return completedExceptionally != null ? completedExceptionally.cause : null;
    }

    private final ChildHandleNode firstChild(Incomplete incomplete) {
        ChildHandleNode childHandleNode = !(incomplete instanceof ChildHandleNode) ? null : incomplete;
        if (childHandleNode != null) {
            return childHandleNode;
        }
        incomplete = incomplete.getList();
        return incomplete != null ? nextChild(incomplete) : null;
    }

    private final boolean tryWaitForChild(JobSupport$Finishing jobSupport$Finishing, ChildHandleNode childHandleNode, Object obj) {
        while (DefaultImpls.invokeOnCompletion$default(childHandleNode.childJob, false, false, new JobSupport$ChildCompletion(this, jobSupport$Finishing, childHandleNode, obj), 1, null) == NonDisposableHandle.INSTANCE) {
            childHandleNode = nextChild(childHandleNode);
            if (childHandleNode == null) {
                return null;
            }
        }
        return true;
    }

    private final void continueCompleting(JobSupport$Finishing jobSupport$Finishing, ChildHandleNode childHandleNode, Object obj) {
        if (DebugKt.getASSERTIONS_ENABLED()) {
            if ((getState$kotlinx_coroutines_core() == jobSupport$Finishing ? 1 : null) == null) {
                throw new AssertionError();
            }
        }
        childHandleNode = nextChild(childHandleNode);
        if (childHandleNode == null || tryWaitForChild(jobSupport$Finishing, childHandleNode, obj) == null) {
            afterCompletion(finalizeFinishingState(jobSupport$Finishing, obj));
        }
    }

    private final ChildHandleNode nextChild(@NotNull LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.isRemoved()) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.getPrevNode();
        }
        while (true) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.getNextNode();
            if (!lockFreeLinkedListNode.isRemoved()) {
                if (lockFreeLinkedListNode instanceof ChildHandleNode) {
                    return (ChildHandleNode) lockFreeLinkedListNode;
                }
                if (lockFreeLinkedListNode instanceof NodeList) {
                    return null;
                }
            }
        }
    }

    @NotNull
    public final Sequence<Job> getChildren() {
        return SequencesKt.sequence(new JobSupport$children$1(this, null));
    }

    @NotNull
    public final ChildHandle attachChild(@NotNull ChildJob childJob) {
        childJob = DefaultImpls.invokeOnCompletion$default(this, true, false, new ChildHandleNode(this, childJob), 2, null);
        if (childJob != null) {
            return (ChildHandle) childJob;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
    }

    public void handleOnCompletionException$kotlinx_coroutines_core(@NotNull Throwable th) {
        throw th;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(toDebugString());
        stringBuilder.append('@');
        stringBuilder.append(DebugStringsKt.getHexAddress(this));
        return stringBuilder.toString();
    }

    @NotNull
    @InternalCoroutinesApi
    public final String toDebugString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(nameString$kotlinx_coroutines_core());
        stringBuilder.append('{');
        stringBuilder.append(stateString(getState$kotlinx_coroutines_core()));
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    @NotNull
    public String nameString$kotlinx_coroutines_core() {
        return DebugStringsKt.getClassSimpleName(this);
    }

    private final String stateString(Object obj) {
        String str = "Active";
        if (obj instanceof JobSupport$Finishing) {
            JobSupport$Finishing jobSupport$Finishing = (JobSupport$Finishing) obj;
            if (jobSupport$Finishing.isCancelling()) {
                return "Cancelling";
            }
            if (jobSupport$Finishing.isCompleting() != null) {
                return "Completing";
            }
            return str;
        } else if (!(obj instanceof Incomplete)) {
            return (obj instanceof CompletedExceptionally) != null ? "Cancelled" : "Completed";
        } else {
            if (((Incomplete) obj).isActive() != null) {
                return str;
            }
            return "New";
        }
    }

    private final boolean isCancelling(@NotNull Incomplete incomplete) {
        return (!(incomplete instanceof JobSupport$Finishing) || ((JobSupport$Finishing) incomplete).isCancelling() == null) ? null : true;
    }

    public final boolean isCompletedExceptionally() {
        return getState$kotlinx_coroutines_core() instanceof CompletedExceptionally;
    }

    @Nullable
    public final Throwable getCompletionExceptionOrNull() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (((state$kotlinx_coroutines_core instanceof Incomplete) ^ 1) != 0) {
            return getExceptionOrNull(state$kotlinx_coroutines_core);
        }
        throw new IllegalStateException("This job has not completed yet".toString());
    }

    @Nullable
    public final Object getCompletedInternal$kotlinx_coroutines_core() {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (((state$kotlinx_coroutines_core instanceof Incomplete) ^ 1) == 0) {
            throw new IllegalStateException("This job has not completed yet".toString());
        } else if (!(state$kotlinx_coroutines_core instanceof CompletedExceptionally)) {
            return JobSupportKt.unboxState(state$kotlinx_coroutines_core);
        } else {
            throw ((CompletedExceptionally) state$kotlinx_coroutines_core).cause;
        }
    }

    @Nullable
    public final Object awaitInternal$kotlinx_coroutines_core(@NotNull Continuation<Object> continuation) {
        Object state$kotlinx_coroutines_core;
        do {
            state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof Incomplete)) {
                if (!(state$kotlinx_coroutines_core instanceof CompletedExceptionally)) {
                    return JobSupportKt.unboxState(state$kotlinx_coroutines_core);
                }
                Throwable th = ((CompletedExceptionally) state$kotlinx_coroutines_core).cause;
                if (!DebugKt.getRECOVER_STACK_TRACES()) {
                    throw th;
                } else if (continuation instanceof CoroutineStackFrame) {
                    throw StackTraceRecoveryKt.access$recoverFromStackFrame(th, (CoroutineStackFrame) continuation);
                } else {
                    throw th;
                }
            }
        } while (startInternal(state$kotlinx_coroutines_core) < 0);
        return awaitSuspend(continuation);
    }

    @Nullable
    final /* synthetic */ Object awaitSuspend(@NotNull Continuation<Object> continuation) {
        Object jobSupport$AwaitContinuation = new JobSupport$AwaitContinuation(IntrinsicsKt.intercepted(continuation), this);
        CancellableContinuationKt.disposeOnCancellation(jobSupport$AwaitContinuation, invokeOnCompletion(new ResumeAwaitOnCompletion(this, jobSupport$AwaitContinuation)));
        jobSupport$AwaitContinuation = jobSupport$AwaitContinuation.getResult();
        if (jobSupport$AwaitContinuation == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return jobSupport$AwaitContinuation;
    }

    public final <T, R> void selectAwaitCompletion$kotlinx_coroutines_core(@NotNull SelectInstance<? super R> selectInstance, @NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2) {
        Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
        if (state$kotlinx_coroutines_core instanceof CompletedExceptionally) {
            selectInstance.resumeSelectWithException(((CompletedExceptionally) state$kotlinx_coroutines_core).cause);
        } else {
            CancellableKt.startCoroutineCancellable(function2, JobSupportKt.unboxState(state$kotlinx_coroutines_core), selectInstance.getCompletion());
        }
    }

    @Nullable
    public final Object getState$kotlinx_coroutines_core() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof OpDescriptor)) {
                return obj;
            }
            ((OpDescriptor) obj).perform(this);
        }
    }

    private final void notifyCompletion(@NotNull NodeList nodeList, Throwable th) {
        Object next = nodeList.getNext();
        if (next != null) {
            Throwable th2 = null;
            for (LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) next; (Intrinsics.areEqual(lockFreeLinkedListNode, nodeList) ^ 1) != 0; lockFreeLinkedListNode = lockFreeLinkedListNode.getNextNode()) {
                if (lockFreeLinkedListNode instanceof JobNode) {
                    JobNode jobNode = (JobNode) lockFreeLinkedListNode;
                    try {
                        jobNode.invoke(th);
                    } catch (Throwable th3) {
                        if (th2 != null) {
                            ExceptionsKt.addSuppressed(th2, th3);
                            if (th2 != null) {
                            }
                        }
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Exception in completion handler ");
                        stringBuilder.append(jobNode);
                        stringBuilder.append(" for ");
                        stringBuilder.append(this);
                        th2 = new CompletionHandlerException(stringBuilder.toString(), th3);
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
            if (th2 != null) {
                handleOnCompletionException$kotlinx_coroutines_core(th2);
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }

    private final /* synthetic */ <T extends JobNode<?>> void notifyHandlers(NodeList nodeList, Throwable th) {
        Object next = nodeList.getNext();
        if (next != null) {
            Throwable th2 = null;
            for (LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) next; (Intrinsics.areEqual(lockFreeLinkedListNode, nodeList) ^ 1) != 0; lockFreeLinkedListNode = lockFreeLinkedListNode.getNextNode()) {
                Intrinsics.reifiedOperationMarker(3, ExifInterface.GPS_DIRECTION_TRUE);
                if (lockFreeLinkedListNode instanceof LockFreeLinkedListNode) {
                    JobNode jobNode = (JobNode) lockFreeLinkedListNode;
                    try {
                        jobNode.invoke(th);
                    } catch (Throwable th3) {
                        if (th2 != null) {
                            ExceptionsKt.addSuppressed(th2, th3);
                            if (th2 != null) {
                            }
                        }
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Exception in completion handler ");
                        stringBuilder.append(jobNode);
                        stringBuilder.append(" for ");
                        stringBuilder.append(this);
                        th2 = new CompletionHandlerException(stringBuilder.toString(), th3);
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
            if (th2 != null) {
                handleOnCompletionException$kotlinx_coroutines_core(th2);
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlinx.coroutines.internal.Node /* = kotlinx.coroutines.internal.LockFreeLinkedListNode */");
    }

    public final boolean start() {
        while (true) {
            int startInternal = startInternal(getState$kotlinx_coroutines_core());
            if (startInternal == 0) {
                return false;
            }
            if (startInternal == 1) {
                return true;
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.DisposableHandle invokeOnCompletion(boolean r8, boolean r9, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r10) {
        /*
        r7 = this;
        r0 = 0;
        r1 = r0;
    L_0x0002:
        r2 = r7.getState$kotlinx_coroutines_core();
        r3 = r2 instanceof kotlinx.coroutines.Empty;
        if (r3 == 0) goto L_0x0027;
    L_0x000a:
        r3 = r2;
        r3 = (kotlinx.coroutines.Empty) r3;
        r4 = r3.isActive();
        if (r4 == 0) goto L_0x0023;
    L_0x0013:
        if (r1 == 0) goto L_0x0016;
    L_0x0015:
        goto L_0x001a;
    L_0x0016:
        r1 = r7.makeNode(r10, r8);
    L_0x001a:
        r3 = _state$FU;
        r2 = r3.compareAndSet(r7, r2, r1);
        if (r2 == 0) goto L_0x0002;
    L_0x0022:
        return r1;
    L_0x0023:
        r7.promoteEmptyToNodeList(r3);
        goto L_0x0002;
    L_0x0027:
        r3 = r2 instanceof kotlinx.coroutines.Incomplete;
        if (r3 == 0) goto L_0x0095;
    L_0x002b:
        r3 = r2;
        r3 = (kotlinx.coroutines.Incomplete) r3;
        r3 = r3.getList();
        if (r3 != 0) goto L_0x0044;
    L_0x0034:
        if (r2 == 0) goto L_0x003c;
    L_0x0036:
        r2 = (kotlinx.coroutines.JobNode) r2;
        r7.promoteSingleToNodeList(r2);
        goto L_0x0002;
    L_0x003c:
        r8 = new kotlin.TypeCastException;
        r9 = "null cannot be cast to non-null type kotlinx.coroutines.JobNode<*>";
        r8.<init>(r9);
        throw r8;
    L_0x0044:
        r4 = kotlinx.coroutines.NonDisposableHandle.INSTANCE;
        if (r8 == 0) goto L_0x007e;
    L_0x0048:
        r5 = r2 instanceof kotlinx.coroutines.JobSupport$Finishing;
        if (r5 == 0) goto L_0x007e;
    L_0x004c:
        monitor-enter(r2);
        r5 = r2;
        r5 = (kotlinx.coroutines.JobSupport$Finishing) r5;	 Catch:{ all -> 0x007b }
        r5 = r5.getRootCause();	 Catch:{ all -> 0x007b }
        if (r5 == 0) goto L_0x0063;
    L_0x0056:
        r6 = r10 instanceof kotlinx.coroutines.ChildHandleNode;	 Catch:{ all -> 0x007b }
        if (r6 == 0) goto L_0x0077;
    L_0x005a:
        r6 = r2;
        r6 = (kotlinx.coroutines.JobSupport$Finishing) r6;	 Catch:{ all -> 0x007b }
        r6 = r6.isCompleting();	 Catch:{ all -> 0x007b }
        if (r6 != 0) goto L_0x0077;
    L_0x0063:
        if (r1 == 0) goto L_0x0066;
    L_0x0065:
        goto L_0x006a;
    L_0x0066:
        r1 = r7.makeNode(r10, r8);	 Catch:{ all -> 0x007b }
    L_0x006a:
        r4 = r7.addLastAtomic(r2, r3, r1);	 Catch:{ all -> 0x007b }
        if (r4 != 0) goto L_0x0072;
    L_0x0070:
        monitor-exit(r2);
        goto L_0x0002;
    L_0x0072:
        if (r5 != 0) goto L_0x0076;
    L_0x0074:
        monitor-exit(r2);
        return r1;
    L_0x0076:
        r4 = r1;
    L_0x0077:
        r6 = kotlin.Unit.INSTANCE;	 Catch:{ all -> 0x007b }
        monitor-exit(r2);
        goto L_0x007f;
    L_0x007b:
        r8 = move-exception;
        monitor-exit(r2);
        throw r8;
    L_0x007e:
        r5 = r0;
    L_0x007f:
        if (r5 == 0) goto L_0x0087;
    L_0x0081:
        if (r9 == 0) goto L_0x0086;
    L_0x0083:
        r10.invoke(r5);
    L_0x0086:
        return r4;
    L_0x0087:
        if (r1 == 0) goto L_0x008a;
    L_0x0089:
        goto L_0x008e;
    L_0x008a:
        r1 = r7.makeNode(r10, r8);
    L_0x008e:
        r2 = r7.addLastAtomic(r2, r3, r1);
        if (r2 == 0) goto L_0x0002;
    L_0x0094:
        return r1;
    L_0x0095:
        if (r9 == 0) goto L_0x00a5;
    L_0x0097:
        r8 = r2 instanceof kotlinx.coroutines.CompletedExceptionally;
        if (r8 != 0) goto L_0x009c;
    L_0x009b:
        r2 = r0;
    L_0x009c:
        r2 = (kotlinx.coroutines.CompletedExceptionally) r2;
        if (r2 == 0) goto L_0x00a2;
    L_0x00a0:
        r0 = r2.cause;
    L_0x00a2:
        r10.invoke(r0);
    L_0x00a5:
        r8 = kotlinx.coroutines.NonDisposableHandle.INSTANCE;
        return r8;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobSupport.invokeOnCompletion(boolean, boolean, kotlin.jvm.functions.Function1):kotlinx.coroutines.DisposableHandle");
    }

    private final boolean addLastAtomic(Object obj, NodeList nodeList, JobNode<?> jobNode) {
        CondAddOp jobSupport$addLastAtomic$$inlined$addLastIf$1 = new JobSupport$addLastAtomic$$inlined$addLastIf$1(jobNode, jobNode, this, obj);
        while (true) {
            obj = nodeList.getPrevNode().tryCondAddNext(jobNode, nodeList, jobSupport$addLastAtomic$$inlined$addLastIf$1);
            if (obj == 1) {
                return true;
            }
            if (obj == 2) {
                return false;
            }
        }
    }

    private final boolean joinInternal() {
        Object state$kotlinx_coroutines_core;
        do {
            state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof Incomplete)) {
                return false;
            }
        } while (startInternal(state$kotlinx_coroutines_core) < 0);
        return true;
    }

    @Nullable
    final /* synthetic */ Object joinSuspend(@NotNull Continuation<? super Unit> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        CancellableContinuationKt.disposeOnCancellation(cancellableContinuationImpl, invokeOnCompletion(new ResumeOnCompletion(this, cancellableContinuationImpl)));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final <R> void registerSelectClause0(@NotNull SelectInstance<? super R> selectInstance, @NotNull Function1<? super Continuation<? super R>, ? extends Object> function1) {
        Object state$kotlinx_coroutines_core;
        do {
            state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (!selectInstance.isSelected()) {
                if (!(state$kotlinx_coroutines_core instanceof Incomplete)) {
                    if (selectInstance.trySelect()) {
                        UndispatchedKt.startCoroutineUnintercepted(function1, selectInstance.getCompletion());
                    }
                    return;
                }
            } else {
                return;
            }
        } while (startInternal(state$kotlinx_coroutines_core) != 0);
        selectInstance.disposeOnSelect(invokeOnCompletion(new SelectJoinOnCompletion(this, selectInstance, function1)));
    }

    public final void removeNode$kotlinx_coroutines_core(@NotNull JobNode<?> jobNode) {
        JobNode<?> state$kotlinx_coroutines_core;
        do {
            state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (!(state$kotlinx_coroutines_core instanceof JobNode)) {
                if ((state$kotlinx_coroutines_core instanceof Incomplete) && state$kotlinx_coroutines_core.getList() != null) {
                    jobNode.remove();
                }
                return;
            } else if (state$kotlinx_coroutines_core != jobNode) {
                return;
            }
        } while (!_state$FU.compareAndSet(this, state$kotlinx_coroutines_core, JobSupportKt.access$getEMPTY_ACTIVE$p()));
    }

    public void cancel(@Nullable CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(cancellationExceptionMessage(), null, this);
        }
        cancelInternal(cancellationException);
    }

    private final Object cancelMakeCompleting(Object obj) {
        Symbol tryMakeCompleting;
        do {
            Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (state$kotlinx_coroutines_core instanceof Incomplete) {
                if (!(state$kotlinx_coroutines_core instanceof JobSupport$Finishing) || !((JobSupport$Finishing) state$kotlinx_coroutines_core).isCompleting()) {
                    tryMakeCompleting = tryMakeCompleting(state$kotlinx_coroutines_core, new CompletedExceptionally(createCauseException(obj), false, 2, null));
                }
            }
            return JobSupportKt.access$getCOMPLETING_ALREADY$p();
        } while (tryMakeCompleting == JobSupportKt.access$getCOMPLETING_RETRY$p());
        return tryMakeCompleting;
    }

    public static /* synthetic */ JobCancellationException defaultCancellationException$kotlinx_coroutines_core$default(JobSupport jobSupport, String str, Throwable th, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != null) {
                str = null;
            }
            if ((i & 2) != 0) {
                th = null;
            }
            if (str == null) {
                str = jobSupport.cancellationExceptionMessage();
            }
            return new JobCancellationException(str, th, jobSupport);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: defaultCancellationException");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.Object makeCancelling(java.lang.Object r7) {
        /*
        r6 = this;
        r0 = 0;
        r1 = r0;
    L_0x0002:
        r2 = r6.getState$kotlinx_coroutines_core();
        r3 = r2 instanceof kotlinx.coroutines.JobSupport$Finishing;
        if (r3 == 0) goto L_0x0053;
    L_0x000a:
        monitor-enter(r2);
        r3 = r2;
        r3 = (kotlinx.coroutines.JobSupport$Finishing) r3;	 Catch:{ all -> 0x0050 }
        r3 = r3.isSealed();	 Catch:{ all -> 0x0050 }
        if (r3 == 0) goto L_0x001a;
    L_0x0014:
        r7 = kotlinx.coroutines.JobSupportKt.access$getTOO_LATE_TO_CANCEL$p();	 Catch:{ all -> 0x0050 }
        monitor-exit(r2);
        return r7;
    L_0x001a:
        r3 = r2;
        r3 = (kotlinx.coroutines.JobSupport$Finishing) r3;	 Catch:{ all -> 0x0050 }
        r3 = r3.isCancelling();	 Catch:{ all -> 0x0050 }
        if (r7 != 0) goto L_0x0025;
    L_0x0023:
        if (r3 != 0) goto L_0x0032;
    L_0x0025:
        if (r1 == 0) goto L_0x0028;
    L_0x0027:
        goto L_0x002c;
    L_0x0028:
        r1 = r6.createCauseException(r7);	 Catch:{ all -> 0x0050 }
    L_0x002c:
        r7 = r2;
        r7 = (kotlinx.coroutines.JobSupport$Finishing) r7;	 Catch:{ all -> 0x0050 }
        r7.addExceptionLocked(r1);	 Catch:{ all -> 0x0050 }
    L_0x0032:
        r7 = r2;
        r7 = (kotlinx.coroutines.JobSupport$Finishing) r7;	 Catch:{ all -> 0x0050 }
        r7 = r7.getRootCause();	 Catch:{ all -> 0x0050 }
        r1 = r3 ^ 1;
        if (r1 == 0) goto L_0x003e;
    L_0x003d:
        goto L_0x003f;
    L_0x003e:
        r7 = r0;
    L_0x003f:
        monitor-exit(r2);
        if (r7 == 0) goto L_0x004b;
    L_0x0042:
        r2 = (kotlinx.coroutines.JobSupport$Finishing) r2;
        r0 = r2.getList();
        r6.notifyCancelling(r0, r7);
    L_0x004b:
        r7 = kotlinx.coroutines.JobSupportKt.access$getCOMPLETING_ALREADY$p();
        return r7;
    L_0x0050:
        r7 = move-exception;
        monitor-exit(r2);
        throw r7;
    L_0x0053:
        r3 = r2 instanceof kotlinx.coroutines.Incomplete;
        if (r3 == 0) goto L_0x00a7;
    L_0x0057:
        if (r1 == 0) goto L_0x005a;
    L_0x0059:
        goto L_0x005e;
    L_0x005a:
        r1 = r6.createCauseException(r7);
    L_0x005e:
        r3 = r2;
        r3 = (kotlinx.coroutines.Incomplete) r3;
        r4 = r3.isActive();
        if (r4 == 0) goto L_0x0072;
    L_0x0067:
        r2 = r6.tryMakeCancelling(r3, r1);
        if (r2 == 0) goto L_0x0002;
    L_0x006d:
        r7 = kotlinx.coroutines.JobSupportKt.access$getCOMPLETING_ALREADY$p();
        return r7;
    L_0x0072:
        r3 = new kotlinx.coroutines.CompletedExceptionally;
        r4 = 0;
        r5 = 2;
        r3.<init>(r1, r4, r5, r0);
        r3 = r6.tryMakeCompleting(r2, r3);
        r4 = kotlinx.coroutines.JobSupportKt.access$getCOMPLETING_ALREADY$p();
        if (r3 == r4) goto L_0x008c;
    L_0x0083:
        r2 = kotlinx.coroutines.JobSupportKt.access$getCOMPLETING_RETRY$p();
        if (r3 != r2) goto L_0x008b;
    L_0x0089:
        goto L_0x0002;
    L_0x008b:
        return r3;
    L_0x008c:
        r7 = new java.lang.StringBuilder;
        r7.<init>();
        r0 = "Cannot happen in ";
        r7.append(r0);
        r7.append(r2);
        r7 = r7.toString();
        r0 = new java.lang.IllegalStateException;
        r7 = r7.toString();
        r0.<init>(r7);
        throw r0;
    L_0x00a7:
        r7 = kotlinx.coroutines.JobSupportKt.access$getTOO_LATE_TO_CANCEL$p();
        return r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobSupport.makeCancelling(java.lang.Object):java.lang.Object");
    }

    public final boolean makeCompleting$kotlinx_coroutines_core(@Nullable Object obj) {
        while (true) {
            Symbol tryMakeCompleting = tryMakeCompleting(getState$kotlinx_coroutines_core(), obj);
            if (tryMakeCompleting == JobSupportKt.access$getCOMPLETING_ALREADY$p()) {
                return null;
            }
            if (tryMakeCompleting == JobSupportKt.COMPLETING_WAITING_CHILDREN) {
                return true;
            }
            if (tryMakeCompleting != JobSupportKt.access$getCOMPLETING_RETRY$p()) {
                afterCompletion(tryMakeCompleting);
                return true;
            }
        }
    }

    @Nullable
    public final Object makeCompletingOnce$kotlinx_coroutines_core(@Nullable Object obj) {
        while (true) {
            Symbol tryMakeCompleting = tryMakeCompleting(getState$kotlinx_coroutines_core(), obj);
            if (tryMakeCompleting == JobSupportKt.access$getCOMPLETING_ALREADY$p()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Job ");
                stringBuilder.append(this);
                stringBuilder.append(" is already complete or completing, ");
                stringBuilder.append("but is being completed with ");
                stringBuilder.append(obj);
                throw new IllegalStateException(stringBuilder.toString(), getExceptionOrNull(obj));
            } else if (tryMakeCompleting != JobSupportKt.access$getCOMPLETING_RETRY$p()) {
                return tryMakeCompleting;
            }
        }
    }

    public final <T, R> void registerSelectClause1Internal$kotlinx_coroutines_core(@NotNull SelectInstance<? super R> selectInstance, @NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2) {
        Object state$kotlinx_coroutines_core;
        do {
            state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core();
            if (!selectInstance.isSelected()) {
                if (!(state$kotlinx_coroutines_core instanceof Incomplete)) {
                    if (selectInstance.trySelect()) {
                        if (state$kotlinx_coroutines_core instanceof CompletedExceptionally) {
                            selectInstance.resumeSelectWithException(((CompletedExceptionally) state$kotlinx_coroutines_core).cause);
                        } else {
                            UndispatchedKt.startCoroutineUnintercepted(function2, JobSupportKt.unboxState(state$kotlinx_coroutines_core), selectInstance.getCompletion());
                        }
                    }
                    return;
                }
            } else {
                return;
            }
        } while (startInternal(state$kotlinx_coroutines_core) != 0);
        selectInstance.disposeOnSelect(invokeOnCompletion(new SelectAwaitOnCompletion(this, selectInstance, function2)));
    }
}
