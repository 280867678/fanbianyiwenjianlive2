package cd;

import android.content.Intent;
import android.support.p022v7.widget.ActivityChooserView;
import android.view.View;
import android.widget.AdapterView;
import android.widget.PopupWindow;

/* renamed from: cd.̗̖̗̙̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class View$OnClickListenerC22741 implements View.OnClickListener, View.OnLongClickListener, AdapterView.OnItemClickListener, PopupWindow.OnDismissListener {

    /* renamed from: ̗̖̗̗̙̖̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ ActivityChooserView f68842;

    public View$OnClickListenerC22741(ActivityChooserView activityChooserView) {
        this.f68842 = activityChooserView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        switch (((C22742) adapterView.getAdapter()).getItemViewType(i)) {
            case 0:
                this.f68842.̗̖̖̖̖̗();
                if (!this.f68842.̗̖̗̗̙̖̙) {
                    if (!this.f68842.̗̙̗̗̙̗̖.m73144()) {
                        i++;
                    }
                    Intent intent = this.f68842.̗̙̗̗̙̗̖.getDataModel().m73126(i);
                    if (intent != null) {
                        intent.addFlags(524288);
                        this.f68842.getContext().startActivity(intent);
                        return;
                    }
                    return;
                } else if (i > 0) {
                    this.f68842.̗̙̗̗̙̗̖.getDataModel().m73125(i);
                    return;
                } else {
                    return;
                }
            case 1:
                this.f68842.̙̗̙̙(Integer.MAX_VALUE);
                return;
            default:
                throw new IllegalArgumentException();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f68842.̗̙̗̗̗̗̙) {
            this.f68842.̗̖̖̖̖̗();
            Intent intent = this.f68842.̗̙̗̗̙̗̖.getDataModel().m73126(this.f68842.̗̙̗̗̙̗̖.getDataModel().m69159(this.f68842.̗̙̗̗̙̗̖.m73146()));
            if (intent != null) {
                intent.addFlags(524288);
                this.f68842.getContext().startActivity(intent);
            }
        } else if (view == this.f68842.̗̙̗̗̗̙̖) {
            ActivityChooserView activityChooserView = this.f68842;
            activityChooserView.̗̖̗̗̙̖̙ = false;
            activityChooserView.̙̗̙̙(activityChooserView.̗̙̗̗̗̖̗);
        } else {
            throw new IllegalArgumentException();
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        if (view == this.f68842.̗̙̗̗̗̗̙) {
            if (this.f68842.̗̙̗̗̙̗̖.getCount() > 0) {
                ActivityChooserView activityChooserView = this.f68842;
                activityChooserView.̗̖̗̗̙̖̙ = true;
                activityChooserView.̙̗̙̙(activityChooserView.̗̙̗̗̗̖̗);
            }
            return true;
        }
        throw new IllegalArgumentException();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        m73142();
        if (this.f68842.̗̙̗̗̗̗̗ != null) {
            this.f68842.̗̙̗̗̗̗̗.subUiVisibilityChanged(false);
        }
    }

    /* renamed from: ̗̖̙̙̗̗  reason: not valid java name and contains not printable characters */
    private void m73142() {
        if (this.f68842.̗̖̖̗̖̙̗ != null) {
            this.f68842.̗̖̖̗̖̙̗.onDismiss();
        }
    }
}
