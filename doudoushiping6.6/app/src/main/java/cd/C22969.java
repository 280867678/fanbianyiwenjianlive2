package cd;

import android.content.Context;
import android.database.Cursor;
import android.support.p022v7.app.AlertController;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.CursorAdapter;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̗̙̗̗̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22969 extends CursorAdapter {

    /* renamed from: ̖̙̗̗̗̗  reason: not valid java name and contains not printable characters */
    private final int f69687;

    /* renamed from: ̙̗̖̖̙̙  reason: not valid java name and contains not printable characters */
    private final int f69688;

    /* renamed from: ̙̗̖̙̙̗  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AlertController.RecycleListView f69689;

    /* renamed from: ̙̗̙̖̙̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ C22964 f69690;

    /* renamed from: ̙̗̙̙̖̙  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AlertController f69691;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22969(C22964 r1, Context context, Cursor cursor, boolean z, AlertController.RecycleListView recycleListView, AlertController alertController) {
        super(context, cursor, z);
        this.f69690 = r1;
        this.f69689 = recycleListView;
        this.f69691 = alertController;
        Cursor cursor2 = getCursor();
        this.f69687 = cursor2.getColumnIndexOrThrow(this.f69690.f69648);
        this.f69688 = cursor2.getColumnIndexOrThrow(this.f69690.f69670);
    }

    @Override // android.widget.CursorAdapter
    public void bindView(View view, Context context, Cursor cursor) {
        ((CheckedTextView) view.findViewById(16908308)).setText(cursor.getString(this.f69687));
        AlertController.RecycleListView recycleListView = this.f69689;
        int position = cursor.getPosition();
        boolean z = true;
        if (cursor.getInt(this.f69688) != 1) {
            z = false;
        }
        recycleListView.setItemChecked(position, z);
    }

    @Override // android.widget.CursorAdapter
    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f69690.mInflater.inflate(this.f69691.̖̗̖̙̙̙, viewGroup, false);
    }
}
