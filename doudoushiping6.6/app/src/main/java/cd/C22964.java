package cd;

import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.support.p022v7.app.AlertController;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.SimpleCursorAdapter;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̙̗̗̗̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22964 {
    public ListAdapter mAdapter;
    public final Context mContext;
    public Cursor mCursor;
    public final LayoutInflater mInflater;
    public CharSequence mTitle;
    public View mView;

    /* renamed from: ̖̗̖̖̗̙  reason: not valid java name and contains not printable characters */
    public boolean f69643;

    /* renamed from: ̖̗̖̙̖̙  reason: not valid java name and contains not printable characters */
    public int f69645;

    /* renamed from: ̖̗̖̙̗̙  reason: not valid java name and contains not printable characters */
    public DialogInterface.OnKeyListener f69647;

    /* renamed from: ̖̗̖̙̙̖  reason: not valid java name and contains not printable characters */
    public String f69648;

    /* renamed from: ̖̗̙̖̖̖  reason: not valid java name and contains not printable characters */
    public DialogInterface.OnClickListener f69649;

    /* renamed from: ̖̗̙̖̖̗  reason: not valid java name and contains not printable characters */
    public DialogInterface.OnClickListener f69650;

    /* renamed from: ̖̗̙̖̗̖  reason: not valid java name and contains not printable characters */
    public boolean f69651;

    /* renamed from: ̖̗̙̖̗̗  reason: not valid java name and contains not printable characters */
    public DialogInterface.OnClickListener f69652;

    /* renamed from: ̖̗̙̗̖̖  reason: not valid java name and contains not printable characters */
    public DialogInterface.OnDismissListener f69653;

    /* renamed from: ̖̗̙̗̖̗  reason: not valid java name and contains not printable characters */
    public CharSequence f69654;

    /* renamed from: ̖̗̙̗̗̙  reason: not valid java name and contains not printable characters */
    public AbstractC22974 f69655;

    /* renamed from: ̖̙̗̖̗̖  reason: not valid java name and contains not printable characters */
    public View f69658;

    /* renamed from: ̖̙̗̗̗̙  reason: not valid java name and contains not printable characters */
    public AdapterView.OnItemSelectedListener f69659;

    /* renamed from: ̖̙̗̗̙̖  reason: not valid java name and contains not printable characters */
    public boolean[] f69660;

    /* renamed from: ̖̙̗̗̙̗  reason: not valid java name and contains not printable characters */
    public CharSequence[] f69661;

    /* renamed from: ̙̖̗̗̖̖  reason: not valid java name and contains not printable characters */
    public Drawable f69662;

    /* renamed from: ̙̖̗̗̗̖  reason: not valid java name and contains not printable characters */
    public CharSequence f69663;

    /* renamed from: ̙̖̗̗̗̗  reason: not valid java name and contains not printable characters */
    public Drawable f69664;

    /* renamed from: ̙̖̗̗̙̗  reason: not valid java name and contains not printable characters */
    public CharSequence f69665;

    /* renamed from: ̙̗̖̖̖̙  reason: not valid java name and contains not printable characters */
    public DialogInterface.OnMultiChoiceClickListener f69666;

    /* renamed from: ̙̗̖̙̖̗  reason: not valid java name and contains not printable characters */
    public boolean f69667;

    /* renamed from: ̙̗̙̖̖̙  reason: not valid java name and contains not printable characters */
    public Drawable f69669;

    /* renamed from: ̙̗̙̖̙̗  reason: not valid java name and contains not printable characters */
    public String f69670;

    /* renamed from: ̙̗̙̖̙̙  reason: not valid java name and contains not printable characters */
    public CharSequence f69671;

    /* renamed from: ̙̗̙̙̙̖  reason: not valid java name and contains not printable characters */
    public DialogInterface.OnCancelListener f69672;

    /* renamed from: ̙̗̙̙̙̗  reason: not valid java name and contains not printable characters */
    public DialogInterface.OnClickListener f69673;

    /* renamed from: ̙̗̙̙̙̙  reason: not valid java name and contains not printable characters */
    public Drawable f69674;

    /* renamed from: ̙̙̗̗̖̖  reason: not valid java name and contains not printable characters */
    public int f69675;

    /* renamed from: ̙̙̗̗̗̗  reason: not valid java name and contains not printable characters */
    public int f69676;

    /* renamed from: ̙̙̗̗̗̙  reason: not valid java name and contains not printable characters */
    public int f69677;

    /* renamed from: ̙̙̗̗̙̗  reason: not valid java name and contains not printable characters */
    public int f69678;

    /* renamed from: ̖̗̙̙̗̖  reason: not valid java name and contains not printable characters */
    public int f69657 = 0;

    /* renamed from: ̖̗̖̙̖̖  reason: not valid java name and contains not printable characters */
    public int f69644 = 0;

    /* renamed from: ̖̗̙̙̖̖  reason: not valid java name and contains not printable characters */
    public boolean f69656 = false;

    /* renamed from: ̙̗̖̙̖̙  reason: not valid java name and contains not printable characters */
    public int f69668 = -1;

    /* renamed from: ̖̗̖̙̗̗  reason: not valid java name and contains not printable characters */
    public boolean f69646 = true;
    public boolean mCancelable = true;

    public C22964(Context context) {
        this.mContext = context;
        this.mInflater = (LayoutInflater) context.getSystemService(CryptoBox.decrypt("C6AF466F975BB7A904AA7F170186D626"));
    }

    /* renamed from: ̗ */
    public void m68769(AlertController alertController) {
        View view = this.f69658;
        if (view != null) {
            alertController.setCustomTitle(view);
        } else {
            CharSequence charSequence = this.mTitle;
            if (charSequence != null) {
                alertController.setTitle(charSequence);
            }
            Drawable drawable = this.f69674;
            if (drawable != null) {
                alertController.setIcon(drawable);
            }
            int i = this.f69657;
            if (i != 0) {
                alertController.setIcon(i);
            }
            int i2 = this.f69644;
            if (i2 != 0) {
                alertController.setIcon(alertController.̙̖̙̙(i2));
            }
        }
        CharSequence charSequence2 = this.f69665;
        if (charSequence2 != null) {
            alertController.setMessage(charSequence2);
        }
        if (!(this.f69654 == null && this.f69664 == null)) {
            alertController.̗(-1, this.f69654, this.f69650, null, this.f69664);
        }
        if (!(this.f69663 == null && this.f69662 == null)) {
            alertController.̗(-2, this.f69663, this.f69673, null, this.f69662);
        }
        if (!(this.f69671 == null && this.f69669 == null)) {
            alertController.̗(-3, this.f69671, this.f69649, null, this.f69669);
        }
        if (!(this.f69661 == null && this.mCursor == null && this.mAdapter == null)) {
            m68770(alertController);
        }
        View view2 = this.mView;
        if (view2 == null) {
            int i3 = this.f69678;
            if (i3 != 0) {
                alertController.̗̗̖̖(i3);
            }
        } else if (this.f69656) {
            alertController.setView(view2, this.f69675, this.f69645, this.f69677, this.f69676);
        } else {
            alertController.setView(view2);
        }
    }

    /* renamed from: ̖ */
    private void m68770(AlertController alertController) {
        ListAdapter listAdapter;
        int i;
        AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) this.mInflater.inflate(alertController.̖̗̖̖̖̖, (ViewGroup) null);
        if (this.f69643) {
            Cursor cursor = this.mCursor;
            if (cursor == null) {
                listAdapter = new C22963(this, this.mContext, alertController.̖̗̖̙̙̙, 16908308, this.f69661, recycleListView);
            } else {
                listAdapter = new C22969(this, this.mContext, cursor, false, recycleListView, alertController);
            }
        } else {
            if (this.f69667) {
                i = alertController.̙̖̗̗̙̖;
            } else {
                i = alertController.̖̗̖̙̙̗;
            }
            Cursor cursor2 = this.mCursor;
            if (cursor2 != null) {
                listAdapter = new SimpleCursorAdapter(this.mContext, i, cursor2, new String[]{this.f69648}, new int[]{16908308});
            } else {
                listAdapter = this.mAdapter;
                if (listAdapter == null) {
                    listAdapter = new C22972(this.mContext, i, 16908308, this.f69661);
                }
            }
        }
        AbstractC22974 r1 = this.f69655;
        if (r1 != null) {
            r1.m68768(recycleListView);
        }
        alertController.mAdapter = listAdapter;
        alertController.̙̗̖̙̖̙ = this.f69668;
        if (this.f69652 != null) {
            recycleListView.setOnItemClickListener(new C22968(this, alertController));
        } else if (this.f69666 != null) {
            recycleListView.setOnItemClickListener(new C22967(this, recycleListView, alertController));
        }
        AdapterView.OnItemSelectedListener onItemSelectedListener = this.f69659;
        if (onItemSelectedListener != null) {
            recycleListView.setOnItemSelectedListener(onItemSelectedListener);
        }
        if (this.f69667) {
            recycleListView.setChoiceMode(1);
        } else if (this.f69643) {
            recycleListView.setChoiceMode(2);
        }
        alertController.̖̙̗̙̖̖ = recycleListView;
    }
}
