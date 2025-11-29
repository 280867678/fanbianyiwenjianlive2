package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Annotations;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Channel.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002J\u0011\u0010\u0003\u001a\u00020\u0004H¦Bø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0006\u001a\u00028\u0000H¦\u0002¢\u0006\u0002\u0010\u0007J\u0013\u0010\b\u001a\u00028\u0000H\u0097@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, m3940d2 = {"Lkotlinx/coroutines/channels/ChannelIterator;", ExifInterface.f6153em, "", "hasNext", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "next", "()Ljava/lang/Object;", "next0", "kotlinx-coroutines-core"}, m3939k = 1, m3938mv = {1, 1, 15})
/* renamed from: kotlinx.coroutines.channels.o  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public interface ChannelIterator<E> {
    @Nullable
    /* renamed from: a */
    Object mo3500a(@NotNull Continuation<? super Boolean> continuation);

    /* renamed from: b */
    E mo3499b();

    @Annotations(level = DeprecationLevel.HIDDEN, message = "Since 1.3.0, binary compatibility with versions <= 1.2.x")
    @JvmName(name = "next")
    @Nullable
    /* renamed from: c */
    /* synthetic */ Object mo3498c(@NotNull Continuation<? super E> continuation);

    /* compiled from: Channel.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3939k = 3, m3938mv = {1, 1, 15})
    /* renamed from: kotlinx.coroutines.channels.o$a */
    /* loaded from: classes2.dex */
    public static final class C7085a {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: Channel.kt */
        @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0006\b\u0000\u0010\u0002 \u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0097@"}, m3940d2 = {"next0", "", ExifInterface.f6153em, "continuation", "Lkotlin/coroutines/Continuation;"}, m3939k = 3, m3938mv = {1, 1, 15})
        @DebugMetadata(m3932c = "kotlinx.coroutines.channels.ChannelIterator$DefaultImpls", m3931f = "Channel.kt", m3930i = {0}, m3929l = {461}, m3928m = "next", m3927n = {"$this"}, m3926s = {"L$0"})
        /* renamed from: kotlinx.coroutines.channels.o$a$a */
        /* loaded from: classes2.dex */
        public static final class C7086a extends ContinuationImpl {
            Object L$0;
            int label;
            /* synthetic */ Object result;
            final /* synthetic */ ChannelIterator this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C7086a(ChannelIterator oVar, Continuation continuation) {
                super(continuation);
                this.this$0 = oVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                ChannelIterator oVar = this.this$0;
                return C7085a.m3497a(null, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
        @kotlin.Annotations(level = kotlin.DeprecationLevel.HIDDEN, message = "Since 1.3.0, binary compatibility with versions <= 1.2.x")
        @kotlin.jvm.JvmName(name = "next")
        @org.jetbrains.annotations.Nullable
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static /* synthetic */ <E> java.lang.Object m3497a(kotlinx.coroutines.channels.ChannelIterator<? extends E> r3, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super E> r4) {
            /*
                boolean r0 = r4 instanceof kotlinx.coroutines.channels.ChannelIterator.C7085a.C7086a
                if (r0 == 0) goto L_0x0014
                r0 = r4
                kotlinx.coroutines.channels.o$a$a r0 = (kotlinx.coroutines.channels.ChannelIterator.C7085a.C7086a) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L_0x0014
                int r4 = r0.label
                int r4 = r4 - r2
                r0.label = r4
                goto L_0x0019
            L_0x0014:
                kotlinx.coroutines.channels.o$a$a r0 = new kotlinx.coroutines.channels.o$a$a
                r0.<init>(r3, r4)
            L_0x0019:
                java.lang.Object r4 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                switch(r2) {
                    case 0: goto L_0x0034;
                    case 1: goto L_0x002c;
                    default: goto L_0x0024;
                }
            L_0x0024:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L_0x002c:
                java.lang.Object r3 = r0.L$0
                kotlinx.coroutines.channels.o r3 = (kotlinx.coroutines.channels.ChannelIterator) r3
                kotlin.ResultKt.throwOnFailure(r4)
                goto L_0x0043
            L_0x0034:
                kotlin.ResultKt.throwOnFailure(r4)
                r0.L$0 = r3
                r4 = 1
                r0.label = r4
                java.lang.Object r4 = r3.mo3500a(r0)
                if (r4 != r1) goto L_0x0043
                return r1
            L_0x0043:
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r4 = r4.booleanValue()
                if (r4 == 0) goto L_0x0050
                java.lang.Object r3 = r3.mo3499b()
                return r3
            L_0x0050:
                kotlinx.coroutines.channels.ClosedReceiveChannelException r3 = new kotlinx.coroutines.channels.ClosedReceiveChannelException
                java.lang.String r4 = "Channel was closed"
                r3.<init>(r4)
                java.lang.Throwable r3 = (java.lang.Throwable) r3
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelIterator.C7085a.m3497a(kotlinx.coroutines.channels.o, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
