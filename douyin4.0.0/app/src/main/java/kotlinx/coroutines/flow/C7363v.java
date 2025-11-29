package kotlinx.coroutines.flow;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Inference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.flow.C7363v;
import kotlinx.coroutines.flow.internal.C7221g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Zip.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\\\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001aq\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0003\u0018\u0001\"\u0004\b\u0001\u0010\u00022\u001e\u0010\u0004\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00010\u0005\"\b\u0012\u0004\u0012\u0002H\u00030\u00012*\b\u0004\u0010\u0006\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\n\u001ae\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0003\u0018\u0001\"\u0004\b\u0001\u0010\u00022\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00010\u000b2*\b\u0004\u0010\u0006\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\f\u001a¿\u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u000f\"\u0004\b\u0003\u0010\u0010\"\u0004\b\u0004\u0010\u0011\"\u0004\b\u0005\u0010\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00110\u00012<\b\u0004\u0010\u0006\u001a6\b\u0001\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0017H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\u0018\u001a¥\u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u000f\"\u0004\b\u0003\u0010\u0010\"\u0004\b\u0004\u0010\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00100\u000126\b\u0004\u0010\u0006\u001a0\b\u0001\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0019H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\u001a\u001a\u008b\u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u000f\"\u0004\b\u0003\u0010\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u000120\b\u0005\u0010\u0006\u001a*\b\u0001\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001bH\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\u001c\u001a\u008c\u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012F\u0010\u0006\u001aB\b\u0001\u0012\u0013\u0012\u0011H\r¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\u000e¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(!\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001dH\u0007ø\u0001\u0000¢\u0006\u0002\u0010\"\u001a\u0082\u0001\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0003\u0018\u0001\"\u0004\b\u0001\u0010\u00022\u001e\u0010\u0004\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00010\u0005\"\b\u0012\u0004\u0012\u0002H\u00030\u00012;\b\u0005\u0010\u0006\u001a5\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001d¢\u0006\u0002\b&H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010'\u001av\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0003\u0018\u0001\"\u0004\b\u0001\u0010\u00022\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00010\u000b2;\b\u0005\u0010\u0006\u001a5\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001d¢\u0006\u0002\b&H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010(\u001aÐ\u0001\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u000f\"\u0004\b\u0003\u0010\u0010\"\u0004\b\u0004\u0010\u0011\"\u0004\b\u0005\u0010\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00110\u00012M\b\u0005\u0010\u0006\u001aG\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020$\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0)¢\u0006\u0002\b&H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010*\u001a¶\u0001\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u000f\"\u0004\b\u0003\u0010\u0010\"\u0004\b\u0004\u0010\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00012G\b\u0005\u0010\u0006\u001aA\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020$\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0017¢\u0006\u0002\b&H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010+\u001a\u009c\u0001\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u000f\"\u0004\b\u0003\u0010\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u00012A\b\u0005\u0010\u0006\u001a;\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020$\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0019¢\u0006\u0002\b&H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010,\u001a\u009f\u0001\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012Y\b\u0001\u0010\u0006\u001aS\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020$\u0012\u0013\u0012\u0011H\r¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\u000e¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(!\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001b¢\u0006\u0002\b&H\u0007ø\u0001\u0000¢\u0006\u0002\u0010-\u001a\u008a\u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u0002*\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012F\u0010\u0006\u001aB\b\u0001\u0012\u0013\u0012\u0011H\r¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\u000e¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(!\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001dH\u0007ø\u0001\u0000¢\u0006\u0004\b.\u0010\"\u001a\u009d\u0001\u0010#\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u0002*\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012Y\b\u0001\u0010\u0006\u001aS\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020$\u0012\u0013\u0012\u0011H\r¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0013\u0012\u0011H\u000e¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(!\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001b¢\u0006\u0002\b&H\u0007ø\u0001\u0000¢\u0006\u0004\b/\u0010-\u001aj\u00100\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\r\"\u0004\b\u0001\u0010\u000e\"\u0004\b\u0002\u0010\u0002*\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u00101\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u00012(\u0010\u0006\u001a$\b\u0001\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001dH\u0007ø\u0001\u0000¢\u0006\u0002\u0010\"\u0082\u0002\u0004\n\u0002\b\u0019¨\u00062"}, m3940d2 = {"combine", "Lkotlinx/coroutines/flow/Flow;", "R", ExifInterface.f6164ex, "flows", "", "transform", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "([Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "T1", "T2", "T3", "T4", "T5", "flow", "flow2", "flow3", "flow4", "flow5", "Lkotlin/Function6;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function6;)Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Function5;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function5;)Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Function4;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function4;)Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "a", "b", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "combineTransform", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lkotlin/ExtensionFunctionType;", "([Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "Lkotlin/Function7;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function7;)Lkotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function6;)Lkotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function5;)Lkotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function4;)Lkotlinx/coroutines/flow/Flow;", "flowCombine", "flowCombineTransform", "zip", "other", "kotlinx-coroutines-core"}, m3939k = 5, m3938mv = {1, 1, 15}, m3935xs = "kotlinx/coroutines/flow/FlowKt")
/* renamed from: kotlinx.coroutines.flow.v */
/* loaded from: classes2.dex */
public final /* synthetic */ class C7363v {

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.v$j */
    /* loaded from: classes2.dex */
    public static final class C7373j implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow f36002a;

        /* renamed from: b */
        final /* synthetic */ Flow f36003b;

        /* renamed from: c */
        final /* synthetic */ Function3 f36004c;

        /* compiled from: Zip.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u0002H\u00022\u0006\u0010\u0007\u001a\u0002H\u0003H\u008a@¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m3940d2 = {"<anonymous>", "", "T1", "T2", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "a", "b", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$1$1"}, m3939k = 3, m3938mv = {1, 1, 15})
        /* renamed from: kotlinx.coroutines.flow.v$j$a */
        /* loaded from: classes2.dex */
        static final class C7374a extends SuspendLambda implements Function4<FlowCollector<? super R>, T1, T2, Continuation<? super Unit>, Object> {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            /* renamed from: p$ */
            private FlowCollector f36005p$;
            private Object p$0;
            private Object p$1;
            final /* synthetic */ C7373j this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7374a(Continuation continuation, C7373j jVar) {
                super(4, continuation);
                this.this$0 = jVar;
            }

            @NotNull
            /* renamed from: a */
            public final Continuation<Unit> m2498a(@NotNull FlowCollector<? super R> create, T1 t1, T2 t2, @NotNull Continuation<? super Unit> continuation) {
                Intrinsics.checkParameterIsNotNull(create, "$this$create");
                Intrinsics.checkParameterIsNotNull(continuation, "continuation");
                C7374a aVar = new C7374a(continuation, this.this$0);
                aVar.f36005p$ = create;
                aVar.p$0 = t1;
                aVar.p$1 = t2;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Continuation<? super Unit> continuation) {
                return ((C7374a) m2498a((FlowCollector) obj, obj2, obj3, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x005c A[RETURN] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @org.jetbrains.annotations.Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r5.label
                    switch(r1) {
                        case 0: goto L_0x002d;
                        case 1: goto L_0x001d;
                        case 2: goto L_0x0011;
                        default: goto L_0x0009;
                    }
                L_0x0009:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r0)
                    throw r6
                L_0x0011:
                    java.lang.Object r0 = r5.L$2
                    java.lang.Object r0 = r5.L$1
                    java.lang.Object r0 = r5.L$0
                    kotlinx.coroutines.flow.f r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L_0x005d
                L_0x001d:
                    java.lang.Object r1 = r5.L$3
                    kotlinx.coroutines.flow.f r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                    java.lang.Object r2 = r5.L$2
                    java.lang.Object r3 = r5.L$1
                    java.lang.Object r4 = r5.L$0
                    kotlinx.coroutines.flow.f r4 = (kotlinx.coroutines.flow.FlowCollector) r4
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L_0x004d
                L_0x002d:
                    kotlin.ResultKt.throwOnFailure(r6)
                    kotlinx.coroutines.flow.f r1 = r5.f36005p$
                    java.lang.Object r3 = r5.p$0
                    java.lang.Object r2 = r5.p$1
                    kotlinx.coroutines.flow.v$j r6 = r5.this$0
                    kotlin.jvm.functions.Function3 r6 = r6.f36004c
                    r5.L$0 = r1
                    r5.L$1 = r3
                    r5.L$2 = r2
                    r5.L$3 = r1
                    r4 = 1
                    r5.label = r4
                    java.lang.Object r6 = r6.invoke(r3, r2, r5)
                    if (r6 != r0) goto L_0x004c
                    return r0
                L_0x004c:
                    r4 = r1
                L_0x004d:
                    r5.L$0 = r4
                    r5.L$1 = r3
                    r5.L$2 = r2
                    r2 = 2
                    r5.label = r2
                    java.lang.Object r6 = r1.mo2482a(r6, r5)
                    if (r6 != r0) goto L_0x005d
                    return r0
                L_0x005d:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.C7363v.C7373j.C7374a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public C7373j(Flow eVar, Flow eVar2, Function3 function3) {
            this.f36002a = eVar;
            this.f36003b = eVar2;
            this.f36004c = function3;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return C7221g.m2710a(fVar, this.f36002a, this.f36003b, new C7374a(null, this), continuation);
        }
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: b */
    public static final <T1, T2, R> Flow<R> m2510b(@NotNull Flow<? extends T1> flow, @NotNull Flow<? extends T2> flow2, @NotNull Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> transform) {
        Intrinsics.checkParameterIsNotNull(flow, "flow");
        Intrinsics.checkParameterIsNotNull(flow2, "flow2");
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        return C7191g.m2812b((Flow) flow, (Flow) flow2, (Function3) transform);
    }

    /* compiled from: Zip.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u0005H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m3940d2 = {"<anonymous>", "", "T1", "T2", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m3939k = 3, m3938mv = {1, 1, 15})
    @DebugMetadata(m3932c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$1", m3931f = "Zip.kt", m3930i = {0}, m3929l = {82}, m3928m = "invokeSuspend", m3927n = {"$this$flow"}, m3926s = {"L$0"})
    /* renamed from: kotlinx.coroutines.flow.v$p */
    /* loaded from: classes2.dex */
    public static final class C7380p extends SuspendLambda implements Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Flow $flow;
        final /* synthetic */ Flow $this_combineTransform;
        final /* synthetic */ Function4 $transform;
        Object L$0;
        int label;

        /* renamed from: p$ */
        private FlowCollector f36016p$;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C7380p(Flow eVar, Flow eVar2, Function4 function4, Continuation continuation) {
            super(2, continuation);
            this.$this_combineTransform = eVar;
            this.$flow = eVar2;
            this.$transform = function4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> completion) {
            Intrinsics.checkParameterIsNotNull(completion, "completion");
            C7380p pVar = new C7380p(this.$this_combineTransform, this.$flow, this.$transform, completion);
            pVar.f36016p$ = (FlowCollector) obj;
            return pVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
            return ((C7380p) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* compiled from: Zip.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00052\u0006\u0010\u0006\u001a\u0002H\u00022\u0006\u0010\u0007\u001a\u0002H\u0003H\u008a@¢\u0006\u0004\b\b\u0010\t"}, m3940d2 = {"<anonymous>", "", "T1", "T2", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "a", "b", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, m3939k = 3, m3938mv = {1, 1, 15})
        @DebugMetadata(m3932c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combineTransform$1$1", m3931f = "Zip.kt", m3930i = {0, 0, 0}, m3929l = {83}, m3928m = "invokeSuspend", m3927n = {"$this$combineTransformInternal", "a", "b"}, m3926s = {"L$0", "L$1", "L$2"})
        /* renamed from: kotlinx.coroutines.flow.v$p$1 */
        /* loaded from: classes2.dex */
        public static final class C73811 extends SuspendLambda implements Function4<FlowCollector<? super R>, T1, T2, Continuation<? super Unit>, Object> {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;

            /* renamed from: p$ */
            private FlowCollector f36017p$;
            private Object p$0;
            private Object p$1;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C73811(Continuation continuation) {
                super(4, continuation);
                C7380p.this = r1;
            }

            @NotNull
            /* renamed from: a */
            public final Continuation<Unit> m2492a(@NotNull FlowCollector<? super R> create, T1 t1, T2 t2, @NotNull Continuation<? super Unit> continuation) {
                Intrinsics.checkParameterIsNotNull(create, "$this$create");
                Intrinsics.checkParameterIsNotNull(continuation, "continuation");
                C73811 r0 = new C73811(continuation);
                r0.f36017p$ = create;
                r0.p$0 = t1;
                r0.p$1 = t2;
                return r0;
            }

            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Continuation<? super Unit> continuation) {
                return ((C73811) m2492a((FlowCollector) obj, obj2, obj3, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        FlowCollector fVar = this.f36017p$;
                        Object obj2 = this.p$0;
                        Object obj3 = this.p$1;
                        Function4 function4 = C7380p.this.$transform;
                        this.L$0 = fVar;
                        this.L$1 = obj2;
                        this.L$2 = obj3;
                        this.label = 1;
                        if (function4.invoke(fVar, obj2, obj3, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        Object obj4 = this.L$2;
                        Object obj5 = this.L$1;
                        FlowCollector fVar2 = (FlowCollector) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    FlowCollector fVar = this.f36016p$;
                    this.L$0 = fVar;
                    this.label = 1;
                    if (C7221g.m2710a(fVar, this.$this_combineTransform, this.$flow, new C73811(null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    FlowCollector fVar2 = (FlowCollector) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    @JvmName(name = "flowCombineTransform")
    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T1, T2, R> Flow<R> m2519a(@NotNull Flow<? extends T1> combineTransform, @NotNull Flow<? extends T2> flow, @Inference @NotNull Function4<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super Continuation<? super Unit>, ? extends Object> transform) {
        Intrinsics.checkParameterIsNotNull(combineTransform, "$this$combineTransform");
        Intrinsics.checkParameterIsNotNull(flow, "flow");
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        return C7191g.m2804c(new C7380p(combineTransform, flow, transform, null));
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: b */
    public static final <T1, T2, R> Flow<R> m2509b(@NotNull Flow<? extends T1> flow, @NotNull Flow<? extends T2> flow2, @Inference @NotNull Function4<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super Continuation<? super Unit>, ? extends Object> transform) {
        Intrinsics.checkParameterIsNotNull(flow, "flow");
        Intrinsics.checkParameterIsNotNull(flow2, "flow2");
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        return C7191g.m2804c(new FlowKt__ZipKt$combineTransform$$inlined$combineTransform$1(new Flow[]{flow, flow2}, null, transform));
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__MigrationKt$combine$$inlined$unsafeFlow$1"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.v$a */
    /* loaded from: classes2.dex */
    public static final class C7364a implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow[] f35984a;

        /* renamed from: b */
        final /* synthetic */ Function4 f35985b;

        public C7364a(Flow[] eVarArr, Function4 function4) {
            this.f35984a = eVarArr;
            this.f35985b = function4;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return C7221g.m2709a(fVar, this.f35984a, new Zip(this), new FlowKt__MigrationKt$combine$$inlined$combine$1$3(null, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2507b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__MigrationKt$combine$$inlined$combine$1$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C7363v.C7364a.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            InlineMarker.mark(0);
            C7221g.m2709a(fVar, this.f35984a, new Zip(this), new FlowKt__MigrationKt$combine$$inlined$combine$1$3(null, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__MigrationKt$combine$$inlined$unsafeFlow$2"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.v$b */
    /* loaded from: classes2.dex */
    public static final class C7365b implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow[] f35986a;

        /* renamed from: b */
        final /* synthetic */ Function5 f35987b;

        public C7365b(Flow[] eVarArr, Function5 function5) {
            this.f35986a = eVarArr;
            this.f35987b = function5;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return C7221g.m2709a(fVar, this.f35986a, new FlowKt__MigrationKt$combine$$inlined$combine$2$2(this), new FlowKt__MigrationKt$combine$$inlined$combine$2$3(null, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2506b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__MigrationKt$combine$$inlined$combine$2$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C7363v.C7365b.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            InlineMarker.mark(0);
            C7221g.m2709a(fVar, this.f35986a, new FlowKt__MigrationKt$combine$$inlined$combine$2$2(this), new FlowKt__MigrationKt$combine$$inlined$combine$2$3(null, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__MigrationKt$combine$$inlined$unsafeFlow$3"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.v$c */
    /* loaded from: classes2.dex */
    public static final class C7366c implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow[] f35988a;

        /* renamed from: b */
        final /* synthetic */ Function6 f35989b;

        public C7366c(Flow[] eVarArr, Function6 function6) {
            this.f35988a = eVarArr;
            this.f35989b = function6;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return C7221g.m2709a(fVar, this.f35988a, new FlowKt__MigrationKt$combine$$inlined$combine$3$2(this), new FlowKt__MigrationKt$combine$$inlined$combine$3$3(null, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2505b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__MigrationKt$combine$$inlined$combine$3$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C7363v.C7366c.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            InlineMarker.mark(0);
            C7221g.m2709a(fVar, this.f35988a, new FlowKt__MigrationKt$combine$$inlined$combine$3$2(this), new FlowKt__MigrationKt$combine$$inlined$combine$3$3(null, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.v$d */
    /* loaded from: classes2.dex */
    public static final class C7367d implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow[] f35990a;

        /* renamed from: b */
        final /* synthetic */ Function2 f35991b;

        public C7367d(Flow[] eVarArr, Function2 function2) {
            this.f35990a = eVarArr;
            this.f35991b = function2;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            Flow[] eVarArr = this.f35990a;
            Intrinsics.needClassReification();
            Intrinsics.needClassReification();
            return C7221g.m2709a(fVar, eVarArr, new FlowKt__MigrationKt$combine$$inlined$unsafeFlow$1$lambda$1(this), new FlowKt__MigrationKt$combine$$inlined$unsafeFlow$1$lambda$2(null, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2504b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__MigrationKt$combine$$inlined$unsafeFlow$1$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C7363v.C7367d.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            Flow[] eVarArr = this.f35990a;
            Intrinsics.needClassReification();
            Intrinsics.needClassReification();
            InlineMarker.mark(0);
            C7221g.m2709a(fVar, eVarArr, new FlowKt__MigrationKt$combine$$inlined$unsafeFlow$1$lambda$1(this), new FlowKt__MigrationKt$combine$$inlined$unsafeFlow$1$lambda$2(null, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.v$e */
    /* loaded from: classes2.dex */
    public static final class C7368e implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow[] f35992a;

        /* renamed from: b */
        final /* synthetic */ Function2 f35993b;

        public C7368e(Flow[] eVarArr, Function2 function2) {
            this.f35992a = eVarArr;
            this.f35993b = function2;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            Flow[] eVarArr = this.f35992a;
            Intrinsics.needClassReification();
            Intrinsics.needClassReification();
            return C7221g.m2709a(fVar, eVarArr, new FlowKt__MigrationKt$combine$$inlined$unsafeFlow$2$lambda$1(this), new FlowKt__MigrationKt$combine$$inlined$unsafeFlow$2$lambda$2(null, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2503b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__MigrationKt$combine$$inlined$unsafeFlow$2$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C7363v.C7368e.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            Flow[] eVarArr = this.f35992a;
            Intrinsics.needClassReification();
            Intrinsics.needClassReification();
            InlineMarker.mark(0);
            C7221g.m2709a(fVar, eVarArr, new FlowKt__MigrationKt$combine$$inlined$unsafeFlow$2$lambda$1(this), new FlowKt__MigrationKt$combine$$inlined$unsafeFlow$2$lambda$2(null, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.v$f */
    /* loaded from: classes2.dex */
    public static final class C7369f implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow[] f35994a;

        /* renamed from: b */
        final /* synthetic */ Function2 f35995b;

        public C7369f(Flow[] eVarArr, Function2 function2) {
            this.f35994a = eVarArr;
            this.f35995b = function2;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            Flow[] eVarArr = this.f35994a;
            Intrinsics.needClassReification();
            Intrinsics.needClassReification();
            return C7221g.m2709a(fVar, eVarArr, new FlowKt__MigrationKt$combine$$inlined$unsafeFlow$3$lambda$1(this), new FlowKt__MigrationKt$combine$$inlined$unsafeFlow$3$lambda$2(null, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2502b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__MigrationKt$combine$$inlined$unsafeFlow$3$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C7363v.C7369f.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            Flow[] eVarArr = this.f35994a;
            Intrinsics.needClassReification();
            Intrinsics.needClassReification();
            InlineMarker.mark(0);
            C7221g.m2709a(fVar, eVarArr, new FlowKt__MigrationKt$combine$$inlined$unsafeFlow$3$lambda$1(this), new FlowKt__MigrationKt$combine$$inlined$unsafeFlow$3$lambda$2(null, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$$inlined$unsafeFlow$2"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.v$g */
    /* loaded from: classes2.dex */
    public static final class C7370g implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow[] f35996a;

        /* renamed from: b */
        final /* synthetic */ Function4 f35997b;

        public C7370g(Flow[] eVarArr, Function4 function4) {
            this.f35996a = eVarArr;
            this.f35997b = function4;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return C7221g.m2709a(fVar, this.f35996a, new FlowKt__ZipKt$combine$$inlined$combine$1$2(this), new FlowKt__ZipKt$combine$$inlined$combine$1$3(null, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2501b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combine$1$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C7363v.C7370g.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            InlineMarker.mark(0);
            C7221g.m2709a(fVar, this.f35996a, new FlowKt__ZipKt$combine$$inlined$combine$1$2(this), new FlowKt__ZipKt$combine$$inlined$combine$1$3(null, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$$inlined$unsafeFlow$3"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.v$h */
    /* loaded from: classes2.dex */
    public static final class C7371h implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow[] f35998a;

        /* renamed from: b */
        final /* synthetic */ Function5 f35999b;

        public C7371h(Flow[] eVarArr, Function5 function5) {
            this.f35998a = eVarArr;
            this.f35999b = function5;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return C7221g.m2709a(fVar, this.f35998a, new FlowKt__ZipKt$combine$$inlined$combine$2$2(this), new FlowKt__ZipKt$combine$$inlined$combine$2$3(null, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2500b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combine$2$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C7363v.C7371h.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            InlineMarker.mark(0);
            C7221g.m2709a(fVar, this.f35998a, new FlowKt__ZipKt$combine$$inlined$combine$2$2(this), new FlowKt__ZipKt$combine$$inlined$combine$2$3(null, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\b"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$$inlined$unsafeFlow$4"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.v$i */
    /* loaded from: classes2.dex */
    public static final class C7372i implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow[] f36000a;

        /* renamed from: b */
        final /* synthetic */ Function6 f36001b;

        public C7372i(Flow[] eVarArr, Function6 function6) {
            this.f36000a = eVarArr;
            this.f36001b = function6;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            return C7221g.m2709a(fVar, this.f36000a, new FlowKt__ZipKt$combine$$inlined$combine$3$2(this), new FlowKt__ZipKt$combine$$inlined$combine$3$3(null, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2499b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combine$3$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C7363v.C7372i.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            InlineMarker.mark(0);
            C7221g.m2709a(fVar, this.f36000a, new FlowKt__ZipKt$combine$$inlined$combine$3$2(this), new FlowKt__ZipKt$combine$$inlined$combine$3$3(null, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.v$k */
    /* loaded from: classes2.dex */
    public static final class C7375k implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow[] f36006a;

        /* renamed from: b */
        final /* synthetic */ Function2 f36007b;

        public C7375k(Flow[] eVarArr, Function2 function2) {
            this.f36006a = eVarArr;
            this.f36007b = function2;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            Flow[] eVarArr = this.f36006a;
            Intrinsics.needClassReification();
            Intrinsics.needClassReification();
            return C7221g.m2709a(fVar, eVarArr, new FlowKt__ZipKt$combine$$inlined$unsafeFlow$2$lambda$1(this), new FlowKt__ZipKt$combine$$inlined$unsafeFlow$2$lambda$2(null, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2497b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$2$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C7363v.C7375k.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            Flow[] eVarArr = this.f36006a;
            Intrinsics.needClassReification();
            Intrinsics.needClassReification();
            InlineMarker.mark(0);
            C7221g.m2709a(fVar, eVarArr, new FlowKt__ZipKt$combine$$inlined$unsafeFlow$2$lambda$1(this), new FlowKt__ZipKt$combine$$inlined$unsafeFlow$2$lambda$2(null, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.v$l */
    /* loaded from: classes2.dex */
    public static final class C7376l implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow[] f36008a;

        /* renamed from: b */
        final /* synthetic */ Function2 f36009b;

        public C7376l(Flow[] eVarArr, Function2 function2) {
            this.f36008a = eVarArr;
            this.f36009b = function2;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            Flow[] eVarArr = this.f36008a;
            Intrinsics.needClassReification();
            Intrinsics.needClassReification();
            return C7221g.m2709a(fVar, eVarArr, new FlowKt__ZipKt$combine$$inlined$unsafeFlow$3$lambda$1(this), new FlowKt__ZipKt$combine$$inlined$unsafeFlow$3$lambda$2(null, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2496b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$3$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C7363v.C7376l.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            Flow[] eVarArr = this.f36008a;
            Intrinsics.needClassReification();
            Intrinsics.needClassReification();
            InlineMarker.mark(0);
            C7221g.m2709a(fVar, eVarArr, new FlowKt__ZipKt$combine$$inlined$unsafeFlow$3$lambda$1(this), new FlowKt__ZipKt$combine$$inlined$unsafeFlow$3$lambda$2(null, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.v$m */
    /* loaded from: classes2.dex */
    public static final class C7377m implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow[] f36010a;

        /* renamed from: b */
        final /* synthetic */ Function2 f36011b;

        public C7377m(Flow[] eVarArr, Function2 function2) {
            this.f36010a = eVarArr;
            this.f36011b = function2;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            Flow[] eVarArr = this.f36010a;
            Intrinsics.needClassReification();
            Intrinsics.needClassReification();
            return C7221g.m2709a(fVar, eVarArr, new FlowKt__ZipKt$combine$$inlined$unsafeFlow$4$lambda$1(this), new FlowKt__ZipKt$combine$$inlined$unsafeFlow$4$lambda$2(null, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2495b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$4$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C7363v.C7377m.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            Flow[] eVarArr = this.f36010a;
            Intrinsics.needClassReification();
            Intrinsics.needClassReification();
            InlineMarker.mark(0);
            C7221g.m2709a(fVar, eVarArr, new FlowKt__ZipKt$combine$$inlined$unsafeFlow$4$lambda$1(this), new FlowKt__ZipKt$combine$$inlined$unsafeFlow$4$lambda$2(null, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.v$n */
    /* loaded from: classes2.dex */
    public static final class C7378n implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow[] f36012a;

        /* renamed from: b */
        final /* synthetic */ Function2 f36013b;

        public C7378n(Flow[] eVarArr, Function2 function2) {
            this.f36012a = eVarArr;
            this.f36013b = function2;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            Flow[] eVarArr = this.f36012a;
            Intrinsics.needClassReification();
            Intrinsics.needClassReification();
            return C7221g.m2709a(fVar, eVarArr, new FlowKt__ZipKt$combine$$inlined$unsafeFlow$5$lambda$1(this), new FlowKt__ZipKt$combine$$inlined$unsafeFlow$5$lambda$2(null, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2494b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$5$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C7363v.C7378n.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            Flow[] eVarArr = this.f36012a;
            Intrinsics.needClassReification();
            Intrinsics.needClassReification();
            InlineMarker.mark(0);
            C7221g.m2709a(fVar, eVarArr, new FlowKt__ZipKt$combine$$inlined$unsafeFlow$5$lambda$1(this), new FlowKt__ZipKt$combine$$inlined$unsafeFlow$5$lambda$2(null, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: SafeCollector.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001f\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0000"}, m3940d2 = {"kotlinx/coroutines/flow/internal/SafeCollectorKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.flow.v$o */
    /* loaded from: classes2.dex */
    public static final class C7379o implements Flow<R> {

        /* renamed from: a */
        final /* synthetic */ Flow[] f36014a;

        /* renamed from: b */
        final /* synthetic */ Function2 f36015b;

        public C7379o(Flow[] eVarArr, Function2 function2) {
            this.f36014a = eVarArr;
            this.f36015b = function2;
        }

        @Override // kotlinx.coroutines.flow.Flow
        @Nullable
        /* renamed from: a */
        public Object mo2481a(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            Flow[] eVarArr = this.f36014a;
            Intrinsics.needClassReification();
            Intrinsics.needClassReification();
            return C7221g.m2709a(fVar, eVarArr, new FlowKt__ZipKt$combine$$inlined$unsafeFlow$6$lambda$1(this), new FlowKt__ZipKt$combine$$inlined$unsafeFlow$6$lambda$2(null, this), continuation);
        }

        @Nullable
        /* renamed from: b */
        public Object m2493b(@NotNull FlowCollector fVar, @NotNull Continuation continuation) {
            InlineMarker.mark(4);
            new ContinuationImpl(continuation) { // from class: kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$6$1
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C7363v.C7379o.this.mo2481a(null, this);
                }
            };
            InlineMarker.mark(5);
            Flow[] eVarArr = this.f36014a;
            Intrinsics.needClassReification();
            Intrinsics.needClassReification();
            InlineMarker.mark(0);
            C7221g.m2709a(fVar, eVarArr, new FlowKt__ZipKt$combine$$inlined$unsafeFlow$6$lambda$1(this), new FlowKt__ZipKt$combine$$inlined$unsafeFlow$6$lambda$2(null, this), continuation);
            InlineMarker.mark(2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
        }
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T1, T2, T3, R> Flow<R> m2518a(@NotNull Flow<? extends T1> flow, @NotNull Flow<? extends T2> flow2, @NotNull Flow<? extends T3> flow3, @Inference @NotNull Function4<? super T1, ? super T2, ? super T3, ? super Continuation<? super R>, ? extends Object> transform) {
        Intrinsics.checkParameterIsNotNull(flow, "flow");
        Intrinsics.checkParameterIsNotNull(flow2, "flow2");
        Intrinsics.checkParameterIsNotNull(flow3, "flow3");
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        return new C7370g(new Flow[]{flow, flow2, flow3}, transform);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T1, T2, T3, R> Flow<R> m2517a(@NotNull Flow<? extends T1> flow, @NotNull Flow<? extends T2> flow2, @NotNull Flow<? extends T3> flow3, @Inference @NotNull Function5<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super T3, ? super Continuation<? super Unit>, ? extends Object> transform) {
        Intrinsics.checkParameterIsNotNull(flow, "flow");
        Intrinsics.checkParameterIsNotNull(flow2, "flow2");
        Intrinsics.checkParameterIsNotNull(flow3, "flow3");
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        return C7191g.m2804c(new FlowKt__ZipKt$combineTransform$$inlined$combineTransform$2(new Flow[]{flow, flow2, flow3}, null, transform));
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T1, T2, T3, T4, R> Flow<R> m2516a(@NotNull Flow<? extends T1> flow, @NotNull Flow<? extends T2> flow2, @NotNull Flow<? extends T3> flow3, @NotNull Flow<? extends T4> flow4, @NotNull Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super Continuation<? super R>, ? extends Object> transform) {
        Intrinsics.checkParameterIsNotNull(flow, "flow");
        Intrinsics.checkParameterIsNotNull(flow2, "flow2");
        Intrinsics.checkParameterIsNotNull(flow3, "flow3");
        Intrinsics.checkParameterIsNotNull(flow4, "flow4");
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        return new C7371h(new Flow[]{flow, flow2, flow3, flow4}, transform);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T1, T2, T3, T4, R> Flow<R> m2515a(@NotNull Flow<? extends T1> flow, @NotNull Flow<? extends T2> flow2, @NotNull Flow<? extends T3> flow3, @NotNull Flow<? extends T4> flow4, @Inference @NotNull Function6<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super Continuation<? super Unit>, ? extends Object> transform) {
        Intrinsics.checkParameterIsNotNull(flow, "flow");
        Intrinsics.checkParameterIsNotNull(flow2, "flow2");
        Intrinsics.checkParameterIsNotNull(flow3, "flow3");
        Intrinsics.checkParameterIsNotNull(flow4, "flow4");
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        return C7191g.m2804c(new FlowKt__ZipKt$combineTransform$$inlined$combineTransform$3(new Flow[]{flow, flow2, flow3, flow4}, null, transform));
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T1, T2, T3, T4, T5, R> Flow<R> m2514a(@NotNull Flow<? extends T1> flow, @NotNull Flow<? extends T2> flow2, @NotNull Flow<? extends T3> flow3, @NotNull Flow<? extends T4> flow4, @NotNull Flow<? extends T5> flow5, @NotNull Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super Continuation<? super R>, ? extends Object> transform) {
        Intrinsics.checkParameterIsNotNull(flow, "flow");
        Intrinsics.checkParameterIsNotNull(flow2, "flow2");
        Intrinsics.checkParameterIsNotNull(flow3, "flow3");
        Intrinsics.checkParameterIsNotNull(flow4, "flow4");
        Intrinsics.checkParameterIsNotNull(flow5, "flow5");
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        return new C7372i(new Flow[]{flow, flow2, flow3, flow4, flow5}, transform);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T1, T2, T3, T4, T5, R> Flow<R> m2513a(@NotNull Flow<? extends T1> flow, @NotNull Flow<? extends T2> flow2, @NotNull Flow<? extends T3> flow3, @NotNull Flow<? extends T4> flow4, @NotNull Flow<? extends T5> flow5, @Inference @NotNull Function7<? super FlowCollector<? super R>, ? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super Continuation<? super Unit>, ? extends Object> transform) {
        Intrinsics.checkParameterIsNotNull(flow, "flow");
        Intrinsics.checkParameterIsNotNull(flow2, "flow2");
        Intrinsics.checkParameterIsNotNull(flow3, "flow3");
        Intrinsics.checkParameterIsNotNull(flow4, "flow4");
        Intrinsics.checkParameterIsNotNull(flow5, "flow5");
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        return C7191g.m2804c(new FlowKt__ZipKt$combineTransform$$inlined$combineTransform$4(new Flow[]{flow, flow2, flow3, flow4, flow5}, null, transform));
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final /* synthetic */ <T, R> Flow<R> m2511a(@NotNull Flow<? extends T>[] flows, @Inference @NotNull Function3<? super FlowCollector<? super R>, ? super T[], ? super Continuation<? super Unit>, ? extends Object> transform) {
        Intrinsics.checkParameterIsNotNull(flows, "flows");
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        Intrinsics.needClassReification();
        return C7191g.m2804c(new FlowKt__ZipKt$combineTransform$6(flows, transform, null));
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final /* synthetic */ <T, R> Flow<R> m2522a(@NotNull Iterable<? extends Flow<? extends T>> flows, @NotNull Function2<? super T[], ? super Continuation<? super R>, ? extends Object> transform) {
        Intrinsics.checkParameterIsNotNull(flows, "flows");
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        Object[] array = CollectionsKt.toList(flows).toArray(new Flow[0]);
        if (array != null) {
            Intrinsics.needClassReification();
            return new C7379o((Flow[]) array, transform);
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final /* synthetic */ <T, R> Flow<R> m2521a(@NotNull Iterable<? extends Flow<? extends T>> flows, @Inference @NotNull Function3<? super FlowCollector<? super R>, ? super T[], ? super Continuation<? super Unit>, ? extends Object> transform) {
        Intrinsics.checkParameterIsNotNull(flows, "flows");
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        Object[] array = CollectionsKt.toList(flows).toArray(new Flow[0]);
        if (array != null) {
            Intrinsics.needClassReification();
            return C7191g.m2804c(new FlowKt__ZipKt$combineTransform$7((Flow[]) array, transform, null));
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: c */
    public static final <T1, T2, R> Flow<R> m2508c(@NotNull Flow<? extends T1> zip, @NotNull Flow<? extends T2> other, @NotNull Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> transform) {
        Intrinsics.checkParameterIsNotNull(zip, "$this$zip");
        Intrinsics.checkParameterIsNotNull(other, "other");
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        return C7221g.m2711a(zip, other, transform);
    }

    @JvmName(name = "flowCombine")
    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final <T1, T2, R> Flow<R> m2520a(@NotNull Flow<? extends T1> combine, @NotNull Flow<? extends T2> flow, @NotNull Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> transform) {
        Intrinsics.checkParameterIsNotNull(combine, "$this$combine");
        Intrinsics.checkParameterIsNotNull(flow, "flow");
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        return new C7373j(combine, flow, transform);
    }

    @ExperimentalCoroutinesApi
    @NotNull
    /* renamed from: a */
    public static final /* synthetic */ <T, R> Flow<R> m2512a(@NotNull Flow<? extends T>[] flows, @NotNull Function2<? super T[], ? super Continuation<? super R>, ? extends Object> transform) {
        Intrinsics.checkParameterIsNotNull(flows, "flows");
        Intrinsics.checkParameterIsNotNull(transform, "transform");
        Intrinsics.needClassReification();
        return new C7378n(flows, transform);
    }
}
