package com.blmvl.blvl.dialog;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.p001v4.app.DialogFragment;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.SaoTalkAdapter;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.SaoTalkOptionBean;
import com.blmvl.blvl.dialog.CommentEditTextDialog;
import com.comod.baselib.list.BaseListViewAdapter;
import java.util.List;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p135d.SmartKeyboardManager;
import p067e.p130f.p131a.p135d.ToastUtil;

@SuppressLint({"ValidFragment"})
/* loaded from: classes.dex */
public class CommentEditTextDialog extends DialogFragment implements BaseListViewAdapter.AbstractC0888a<SaoTalkOptionBean> {

    /* renamed from: b */
    public AbstractC0731b f1066b;

    /* renamed from: c */
    public String f1067c;

    /* renamed from: d */
    public boolean f1068d;

    /* renamed from: e */
    public EditText f1069e;

    /* renamed from: f */
    public View f1070f;

    /* renamed from: g */
    public RecyclerView f1071g;

    /* renamed from: h */
    public ImageView f1072h;

    /* renamed from: i */
    public ImageView f1073i;

    /* renamed from: j */
    public SaoTalkAdapter f1074j;

    /* renamed from: com.blmvl.blvl.dialog.CommentEditTextDialog$a */
    /* loaded from: classes.dex */
    public class C0730a extends HttpCallback {
        public C0730a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            List parseArray;
            super.onSuccess(str, str2, z, z2);
            try {
                if (!TextUtils.isEmpty(str) && (parseArray = JSON.parseArray(str, SaoTalkOptionBean.class)) != null && !parseArray.isEmpty()) {
                    CommentEditTextDialog.this.f1074j.refreshAddItems(parseArray);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.dialog.CommentEditTextDialog$b */
    /* loaded from: classes.dex */
    public interface AbstractC0731b {
        /* renamed from: a */
        void mo10106a(SaoTalkOptionBean saoTalkOptionBean);

        /* renamed from: a */
        void mo10105a(String str);
    }

    public CommentEditTextDialog(@NonNull Context context, boolean z, String str, AbstractC0731b bVar) {
        this.f1066b = bVar;
        this.f1067c = str;
        this.f1068d = z;
    }

    @Override // android.support.p001v4.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.custom_edittext_bottom_popup, (ViewGroup) getDialog().getWindow().findViewById(16908290), false);
        this.f1070f = inflate.findViewById(R.id.contentView);
        this.f1069e = (EditText) inflate.findViewById(R.id.et_comment);
        this.f1072h = (ImageView) inflate.findViewById(R.id.img_mul);
        this.f1073i = (ImageView) inflate.findViewById(R.id.img_send);
        this.f1071g = (RecyclerView) inflate.findViewById(R.id.recyclerView);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.f1071g.setLayoutManager(linearLayoutManager);
        this.f1074j = new SaoTalkAdapter();
        this.f1071g.setAdapter(this.f1074j);
        this.f1074j.setOnItemClickListener(this);
        SmartKeyboardManager.C4319g gVar = new SmartKeyboardManager.C4319g(getActivity());
        gVar.m9173a(this.f1070f);
        gVar.m9168b(this.f1071g);
        gVar.m9172a(this.f1069e);
        gVar.m9174a(R.mipmap.ic_keyboard);
        gVar.m9169b(R.mipmap.ic_sao);
        gVar.m9166c(this.f1072h);
        gVar.m9175a();
        m20571t();
        setCancelable(true);
        return inflate;
    }

    @Override // android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f1068d) {
            EditText editText = this.f1069e;
            editText.setHint("回复 " + this.f1067c);
        } else if (AppUser.getInstance().getUser().isRealVip()) {
            this.f1069e.setHint(CustomWordUtil.m9463a((int) R.string.video_add_comment_hint));
        } else {
            this.f1069e.setHint(CustomWordUtil.m9463a((int) R.string.become_member_to_comment_hint));
        }
        this.f1073i.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommentEditTextDialog.this.m20576a(view);
            }
        });
        m20572r();
    }

    /* renamed from: q */
    public String m20573q() {
        return this.f1069e.getText().toString();
    }

    /* renamed from: r */
    public final void m20572r() {
        HttpUtil.m9652p(new C0730a());
    }

    /* renamed from: t */
    public final void m20571t() {
        Window window = getDialog().getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        window.setBackgroundDrawable(new ColorDrawable(0));
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 80;
        window.setSoftInputMode(16);
        window.setAttributes(attributes);
    }

    /* renamed from: a */
    public /* synthetic */ void m20576a(View view) {
        if (TextUtils.isEmpty(m20573q())) {
            ToastUtil.m9102c(getContext(), getString(R.string.str_comment_content_empty_hint));
            return;
        }
        AbstractC0731b bVar = this.f1066b;
        if (bVar != null) {
            bVar.mo10105a(m20573q());
        }
        dismiss();
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9802a(View view, SaoTalkOptionBean saoTalkOptionBean, int i) {
        try {
            if (!(this.f1066b == null || saoTalkOptionBean == null)) {
                this.f1066b.mo10106a(saoTalkOptionBean);
            }
            dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
