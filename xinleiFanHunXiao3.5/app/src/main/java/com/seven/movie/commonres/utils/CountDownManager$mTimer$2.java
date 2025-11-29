package com.seven.movie.commonres.utils;

import java.util.Timer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m104d2 = {"<anonymous>", "Ljava/util/Timer;", "invoke"}, m103k = 3, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
final class CountDownManager$mTimer$2 extends Lambda implements Function0<Timer> {
    public static final CountDownManager$mTimer$2 INSTANCE = new CountDownManager$mTimer$2();

    CountDownManager$mTimer$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final Timer invoke() {
        return new Timer();
    }
}
