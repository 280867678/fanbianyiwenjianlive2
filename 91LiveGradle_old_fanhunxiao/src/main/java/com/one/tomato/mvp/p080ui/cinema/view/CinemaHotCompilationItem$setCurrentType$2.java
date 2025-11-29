package com.one.tomato.mvp.p080ui.cinema.view;

import android.content.Intent;
import android.view.View;
import com.one.tomato.mvp.p080ui.peripheral.view.PeripheralActivity;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaHotCompilationItem$setCurrentType$2 */
/* compiled from: CinemaHotCompilationItem.kt */
public final class CinemaHotCompilationItem$setCurrentType$2 implements View.OnClickListener {
    final /* synthetic */ CinemaHotCompilationItem this$0;

    CinemaHotCompilationItem$setCurrentType$2(CinemaHotCompilationItem cinemaHotCompilationItem) {
        this.this$0 = cinemaHotCompilationItem;
    }

    public final void onClick(View view) {
        String str = this.this$0.currentType;
        int hashCode = str.hashCode();
        if (hashCode != -2141281128) {
            if (hashCode == -489691951 && str.equals("hot_compilation")) {
                this.this$0.getContext().startActivity(new Intent(this.this$0.getContext(), CinemaHotCompilationActivity.class));
            }
        } else if (str.equals("item_peri")) {
            this.this$0.getContext().startActivity(new Intent(this.this$0.getContext(), PeripheralActivity.class));
        }
    }
}
