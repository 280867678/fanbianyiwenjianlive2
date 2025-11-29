package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Channels.common.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00020\tH\u0087H"}, m3936d2 = {"elementAtOrElse", "", ExifInterface.f4742eg, "Lkotlinx/coroutines/channels/ReceiveChannel;", FirebaseAnalytics.C4012b.f22911Y, "", "defaultValue", "Lkotlin/Function1;", "continuation", "Lkotlin/coroutines/Continuation;"}, m3935k = 3, m3934mv = {1, 1, 15})
@DebugMetadata(m3928c = "kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt", m3927f = "Channels.common.kt", m3926i = {0, 0, 0, 0, 0, 0, 0}, m3925l = {237}, m3924m = "elementAtOrElse", m3923n = {"$this$elementAtOrElse", FirebaseAnalytics.C4012b.f22911Y, "defaultValue", "$this$consume$iv", "cause$iv", "$this$consume", "count"}, m3922s = {"L$0", "I$0", "L$1", "L$2", "L$3", "L$4", "I$1"})
/* loaded from: classes2.dex */
public final class ChannelsKt__Channels_commonKt$elementAtOrElse$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;

    public ChannelsKt__Channels_commonKt$elementAtOrElse$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return C6020q.m3469a((ReceiveChannel) null, 0, (Function1) null, this);
    }
}
