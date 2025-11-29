package androidx.core.view.accessibility;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public interface AccessibilityViewCommand {

    /* loaded from: classes.dex */
    public static abstract class CommandArguments {

        /* renamed from: a */
        public Bundle f3754a;

        /* renamed from: a */
        public void m39334a(Bundle bundle) {
            this.f3754a = bundle;
        }
    }

    /* loaded from: classes.dex */
    public static final class MoveAtGranularityArguments extends CommandArguments {
    }

    /* loaded from: classes.dex */
    public static final class MoveHtmlArguments extends CommandArguments {
    }

    /* loaded from: classes.dex */
    public static final class MoveWindowArguments extends CommandArguments {
    }

    /* loaded from: classes.dex */
    public static final class ScrollToPositionArguments extends CommandArguments {
    }

    /* loaded from: classes.dex */
    public static final class SetProgressArguments extends CommandArguments {
    }

    /* loaded from: classes.dex */
    public static final class SetSelectionArguments extends CommandArguments {
    }

    /* loaded from: classes.dex */
    public static final class SetTextArguments extends CommandArguments {
    }

    /* renamed from: a */
    boolean mo21443a(@NonNull View view, @Nullable CommandArguments commandArguments);
}
