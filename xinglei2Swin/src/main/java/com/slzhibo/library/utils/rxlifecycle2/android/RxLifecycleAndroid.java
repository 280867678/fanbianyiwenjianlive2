package com.slzhibo.library.utils.rxlifecycle2.android;

import android.view.View;
import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleTransformer;
import com.slzhibo.library.utils.rxlifecycle2.OutsideLifecycleException;
import com.slzhibo.library.utils.rxlifecycle2.RxLifecycle;
import com.slzhibo.library.utils.rxlifecycle2.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.functions.Function;

public class RxLifecycleAndroid {
    private static final Function<ActivityEvent, ActivityEvent> ACTIVITY_LIFECYCLE = new Function<ActivityEvent, ActivityEvent>() {
        public ActivityEvent apply(ActivityEvent activityEvent) throws Exception {
            switch (AnonymousClass3.$SwitchMap$com$slzhibo$library$utils$rxlifecycle2$android$ActivityEvent[activityEvent.ordinal()]) {
                case 1:
                    return ActivityEvent.DESTROY;
                case 2:
                    return ActivityEvent.STOP;
                case 3:
                    return ActivityEvent.PAUSE;
                case 4:
                    return ActivityEvent.STOP;
                case 5:
                    return ActivityEvent.DESTROY;
                case 6:
                    throw new OutsideLifecycleException("Cannot bind to Activity lifecycle when outside of it.");
                default:
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Binding to ");
                    stringBuilder.append(activityEvent);
                    stringBuilder.append(" not yet implemented");
                    throw new UnsupportedOperationException(stringBuilder.toString());
            }
        }
    };
    private static final Function<FragmentEvent, FragmentEvent> FRAGMENT_LIFECYCLE = new Function<FragmentEvent, FragmentEvent>() {
        public FragmentEvent apply(FragmentEvent fragmentEvent) throws Exception {
            switch (AnonymousClass3.$SwitchMap$com$slzhibo$library$utils$rxlifecycle2$android$FragmentEvent[fragmentEvent.ordinal()]) {
                case 1:
                    return FragmentEvent.DETACH;
                case 2:
                    return FragmentEvent.DESTROY;
                case 3:
                    return FragmentEvent.DESTROY_VIEW;
                case 4:
                    return FragmentEvent.STOP;
                case 5:
                    return FragmentEvent.PAUSE;
                case 6:
                    return FragmentEvent.STOP;
                case 7:
                    return FragmentEvent.DESTROY_VIEW;
                case 8:
                    return FragmentEvent.DESTROY;
                case 9:
                    return FragmentEvent.DETACH;
                case 10:
                    throw new OutsideLifecycleException("Cannot bind to Fragment lifecycle when outside of it.");
                default:
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Binding to ");
                    stringBuilder.append(fragmentEvent);
                    stringBuilder.append(" not yet implemented");
                    throw new UnsupportedOperationException(stringBuilder.toString());
            }
        }
    };

    /* renamed from: com.slzhibo.library.utils.rxlifecycle2.android.RxLifecycleAndroid$3 */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$slzhibo$library$utils$rxlifecycle2$android$ActivityEvent = new int[ActivityEvent.values().length];
        static final /* synthetic */ int[] $SwitchMap$com$slzhibo$library$utils$rxlifecycle2$android$FragmentEvent = new int[FragmentEvent.values().length];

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
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r0 = com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$slzhibo$library$utils$rxlifecycle2$android$FragmentEvent = r0;
            r0 = 1;
            r1 = $SwitchMap$com$slzhibo$library$utils$rxlifecycle2$android$FragmentEvent;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent.ATTACH;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = r2.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1[r2] = r0;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r1 = 2;
            r2 = $SwitchMap$com$slzhibo$library$utils$rxlifecycle2$android$FragmentEvent;	 Catch:{ NoSuchFieldError -> 0x001f }
            r3 = com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent.CREATE;	 Catch:{ NoSuchFieldError -> 0x001f }
            r3 = r3.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2[r3] = r1;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r2 = 3;
            r3 = $SwitchMap$com$slzhibo$library$utils$rxlifecycle2$android$FragmentEvent;	 Catch:{ NoSuchFieldError -> 0x002a }
            r4 = com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent.CREATE_VIEW;	 Catch:{ NoSuchFieldError -> 0x002a }
            r4 = r4.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r3[r4] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r3 = 4;
            r4 = $SwitchMap$com$slzhibo$library$utils$rxlifecycle2$android$FragmentEvent;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r5 = com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent.START;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r5 = r5.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r4[r5] = r3;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r4 = 5;
            r5 = $SwitchMap$com$slzhibo$library$utils$rxlifecycle2$android$FragmentEvent;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r6 = com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent.RESUME;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r6 = r6.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r5[r6] = r4;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            r5 = 6;
            r6 = $SwitchMap$com$slzhibo$library$utils$rxlifecycle2$android$FragmentEvent;	 Catch:{ NoSuchFieldError -> 0x004b }
            r7 = com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent.PAUSE;	 Catch:{ NoSuchFieldError -> 0x004b }
            r7 = r7.ordinal();	 Catch:{ NoSuchFieldError -> 0x004b }
            r6[r7] = r5;	 Catch:{ NoSuchFieldError -> 0x004b }
        L_0x004b:
            r6 = $SwitchMap$com$slzhibo$library$utils$rxlifecycle2$android$FragmentEvent;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r7 = com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent.STOP;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r7 = r7.ordinal();	 Catch:{ NoSuchFieldError -> 0x0056 }
            r8 = 7;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r6[r7] = r8;	 Catch:{ NoSuchFieldError -> 0x0056 }
        L_0x0056:
            r6 = $SwitchMap$com$slzhibo$library$utils$rxlifecycle2$android$FragmentEvent;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r7 = com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent.DESTROY_VIEW;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r7 = r7.ordinal();	 Catch:{ NoSuchFieldError -> 0x0062 }
            r8 = 8;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r6[r7] = r8;	 Catch:{ NoSuchFieldError -> 0x0062 }
        L_0x0062:
            r6 = $SwitchMap$com$slzhibo$library$utils$rxlifecycle2$android$FragmentEvent;	 Catch:{ NoSuchFieldError -> 0x006e }
            r7 = com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent.DESTROY;	 Catch:{ NoSuchFieldError -> 0x006e }
            r7 = r7.ordinal();	 Catch:{ NoSuchFieldError -> 0x006e }
            r8 = 9;	 Catch:{ NoSuchFieldError -> 0x006e }
            r6[r7] = r8;	 Catch:{ NoSuchFieldError -> 0x006e }
        L_0x006e:
            r6 = $SwitchMap$com$slzhibo$library$utils$rxlifecycle2$android$FragmentEvent;	 Catch:{ NoSuchFieldError -> 0x007a }
            r7 = com.slzhibo.library.utils.rxlifecycle2.android.FragmentEvent.DETACH;	 Catch:{ NoSuchFieldError -> 0x007a }
            r7 = r7.ordinal();	 Catch:{ NoSuchFieldError -> 0x007a }
            r8 = 10;	 Catch:{ NoSuchFieldError -> 0x007a }
            r6[r7] = r8;	 Catch:{ NoSuchFieldError -> 0x007a }
        L_0x007a:
            r6 = com.slzhibo.library.utils.rxlifecycle2.android.ActivityEvent.values();
            r6 = r6.length;
            r6 = new int[r6];
            $SwitchMap$com$slzhibo$library$utils$rxlifecycle2$android$ActivityEvent = r6;
            r6 = $SwitchMap$com$slzhibo$library$utils$rxlifecycle2$android$ActivityEvent;	 Catch:{ NoSuchFieldError -> 0x008d }
            r7 = com.slzhibo.library.utils.rxlifecycle2.android.ActivityEvent.CREATE;	 Catch:{ NoSuchFieldError -> 0x008d }
            r7 = r7.ordinal();	 Catch:{ NoSuchFieldError -> 0x008d }
            r6[r7] = r0;	 Catch:{ NoSuchFieldError -> 0x008d }
        L_0x008d:
            r0 = $SwitchMap$com$slzhibo$library$utils$rxlifecycle2$android$ActivityEvent;	 Catch:{ NoSuchFieldError -> 0x0097 }
            r6 = com.slzhibo.library.utils.rxlifecycle2.android.ActivityEvent.START;	 Catch:{ NoSuchFieldError -> 0x0097 }
            r6 = r6.ordinal();	 Catch:{ NoSuchFieldError -> 0x0097 }
            r0[r6] = r1;	 Catch:{ NoSuchFieldError -> 0x0097 }
        L_0x0097:
            r0 = $SwitchMap$com$slzhibo$library$utils$rxlifecycle2$android$ActivityEvent;	 Catch:{ NoSuchFieldError -> 0x00a1 }
            r1 = com.slzhibo.library.utils.rxlifecycle2.android.ActivityEvent.RESUME;	 Catch:{ NoSuchFieldError -> 0x00a1 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x00a1 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x00a1 }
        L_0x00a1:
            r0 = $SwitchMap$com$slzhibo$library$utils$rxlifecycle2$android$ActivityEvent;	 Catch:{ NoSuchFieldError -> 0x00ab }
            r1 = com.slzhibo.library.utils.rxlifecycle2.android.ActivityEvent.PAUSE;	 Catch:{ NoSuchFieldError -> 0x00ab }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x00ab }
            r0[r1] = r3;	 Catch:{ NoSuchFieldError -> 0x00ab }
        L_0x00ab:
            r0 = $SwitchMap$com$slzhibo$library$utils$rxlifecycle2$android$ActivityEvent;	 Catch:{ NoSuchFieldError -> 0x00b5 }
            r1 = com.slzhibo.library.utils.rxlifecycle2.android.ActivityEvent.STOP;	 Catch:{ NoSuchFieldError -> 0x00b5 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x00b5 }
            r0[r1] = r4;	 Catch:{ NoSuchFieldError -> 0x00b5 }
        L_0x00b5:
            r0 = $SwitchMap$com$slzhibo$library$utils$rxlifecycle2$android$ActivityEvent;	 Catch:{ NoSuchFieldError -> 0x00bf }
            r1 = com.slzhibo.library.utils.rxlifecycle2.android.ActivityEvent.DESTROY;	 Catch:{ NoSuchFieldError -> 0x00bf }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x00bf }
            r0[r1] = r5;	 Catch:{ NoSuchFieldError -> 0x00bf }
        L_0x00bf:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.rxlifecycle2.android.RxLifecycleAndroid.3.<clinit>():void");
        }
    }

    private RxLifecycleAndroid() {
        throw new AssertionError("No instances");
    }

    @CheckResult
    @NonNull
    public static <T> LifecycleTransformer<T> bindActivity(@NonNull Observable<ActivityEvent> observable) {
        return RxLifecycle.bind(observable, ACTIVITY_LIFECYCLE);
    }

    @CheckResult
    @NonNull
    public static <T> LifecycleTransformer<T> bindFragment(@NonNull Observable<FragmentEvent> observable) {
        return RxLifecycle.bind(observable, FRAGMENT_LIFECYCLE);
    }

    @CheckResult
    @NonNull
    public static <T> LifecycleTransformer<T> bindView(@NonNull View view) {
        Preconditions.checkNotNull(view, "view == null");
        return RxLifecycle.bind(Observable.create(new ViewDetachesOnSubscribe(view)));
    }
}
