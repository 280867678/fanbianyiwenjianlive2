package com.toad.jcchat.widgets;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.support.p022v7.app.AlertDialog;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.basic.JCUtil;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.C13472a;

/* renamed from: com.toad.jcchat.widgets.c */
/* loaded from: classes5.dex */
public class C13991c {

    /* renamed from: a */
    private static AlertDialog f48492a;

    /* renamed from: com.toad.jcchat.widgets.c$a */
    /* loaded from: classes5.dex */
    public interface AbstractC13994a {
        /* renamed from: a */
        void mo25453a(AlertDialog alertDialog, String str);
    }

    /* renamed from: a */
    public static SpannableString m25461a(String str) {
        SpannableString spannableString = new SpannableString(str);
        JCCoreInterface.getInstance().richTextSub(spannableString, str, str, Color.parseColor("#232323"));
        return spannableString;
    }

    /* renamed from: a */
    public static void m25466a() {
        AlertDialog alertDialog = f48492a;
        if (alertDialog != null) {
            try {
                alertDialog.hide();
                f48492a = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m25465a(Context context, DialogInterface.OnClickListener onClickListener) {
        AlertDialog alertDialog = f48492a;
        if (alertDialog != null) {
            try {
                alertDialog.hide();
                f48492a = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        SpannableString spannableString = new SpannableString("删除好友");
        C13472a.m26100a().m26086a(spannableString, "删除好友", "删除好友", Color.parseColor("#333333"));
        SpannableString spannableString2 = new SpannableString("确定要删除好友吗？");
        C13472a.m26100a().m26086a(spannableString2, "确定要删除好友吗？", "确定要删除好友吗？", Color.parseColor("#727272"));
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(spannableString);
        builder.setMessage(spannableString2);
        builder.setNegativeButton(m25457b("取消"), (DialogInterface.OnClickListener) null);
        builder.setPositiveButton("确定", onClickListener);
        try {
            AlertDialog show = builder.show();
            f48492a = show;
            show.setCanceledOnTouchOutside(false);
            m25464a(context, f48492a);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m25464a(Context context, AlertDialog alertDialog) {
        DisplayMetrics screenRelatedInformation;
        Window window;
        if (alertDialog != null && context != null && (screenRelatedInformation = JCUtil.getScreenRelatedInformation(context)) != null && (window = alertDialog.getWindow()) != null) {
            window.setBackgroundDrawableResource(C13465R.C13467drawable.jcchat_shape_dialog_bg);
            window.setLayout((int) (screenRelatedInformation.widthPixels - JCUtil.dp2px(context, 78.0f)), -2);
        }
    }

    /* renamed from: a */
    public static void m25463a(Context context, final AbstractC13994a aVar) {
        AlertDialog alertDialog = f48492a;
        if (alertDialog != null) {
            try {
                alertDialog.hide();
                f48492a = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(m25461a("确定举报此用户?"));
        builder.setView(C13465R.C13469layout.jcchat_item_report);
        builder.setNegativeButton(m25457b("取消"), (DialogInterface.OnClickListener) null);
        builder.setPositiveButton("确定", (DialogInterface.OnClickListener) null);
        try {
            AlertDialog show = builder.show();
            f48492a = show;
            show.setCanceledOnTouchOutside(false);
            final EditText editText = (EditText) f48492a.findViewById(C13465R.C13468id.et_text);
            final TextView textView = (TextView) f48492a.findViewById(C13465R.C13468id.tv_count);
            editText.addTextChangedListener(new TextWatcher() { // from class: com.toad.jcchat.widgets.c.1
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    EditText editText2 = editText;
                    if (editText2 != null) {
                        String obj = editText2.getText().toString();
                        TextView textView2 = textView;
                        textView2.setText("" + obj.length() + "/100");
                    }
                }
            });
            f48492a.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.widgets.c.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    String trim = editText.getText().toString().trim();
                    AbstractC13994a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.mo25453a(C13991c.f48492a, trim);
                    }
                }
            });
            m25464a(context, f48492a);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static void m25462a(Context context, String str, DialogInterface.OnClickListener onClickListener) {
        AlertDialog alertDialog = f48492a;
        if (alertDialog != null) {
            try {
                alertDialog.hide();
                f48492a = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        SpannableString spannableString = new SpannableString("撤销管理员");
        C13472a.m26100a().m26086a(spannableString, "撤销管理员", "撤销管理员", Color.parseColor("#333333"));
        SpannableString spannableString2 = new SpannableString("确定要解除该用户的管理员权限吗？");
        C13472a.m26100a().m26086a(spannableString2, "确定要解除该用户的管理员权限吗？", "确定要解除该用户的管理员权限吗？", Color.parseColor("#727272"));
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(spannableString);
        builder.setMessage(spannableString2);
        builder.setNegativeButton(m25457b("取消"), (DialogInterface.OnClickListener) null);
        builder.setPositiveButton("确定", onClickListener);
        try {
            AlertDialog show = builder.show();
            f48492a = show;
            show.setCanceledOnTouchOutside(false);
            m25464a(context, f48492a);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    public static SpannableString m25457b(String str) {
        SpannableString spannableString = new SpannableString(str);
        JCCoreInterface.getInstance().richTextSub(spannableString, str, str, Color.parseColor("#999999"));
        return spannableString;
    }

    /* renamed from: b */
    public static void m25459b(Context context, DialogInterface.OnClickListener onClickListener) {
        AlertDialog alertDialog = f48492a;
        if (alertDialog != null) {
            try {
                alertDialog.hide();
                f48492a = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        SpannableString spannableString = new SpannableString("移出群聊");
        C13472a.m26100a().m26086a(spannableString, "移出群聊", "移出群聊", Color.parseColor("#333333"));
        SpannableString spannableString2 = new SpannableString("你已被移出群聊！");
        C13472a.m26100a().m26086a(spannableString2, "你已被移出群聊！", "你已被移出群聊！", Color.parseColor("#727272"));
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(spannableString);
        builder.setMessage(spannableString2);
        builder.setPositiveButton("确定", onClickListener);
        try {
            AlertDialog show = builder.show();
            f48492a = show;
            show.setCanceledOnTouchOutside(false);
            m25464a(context, f48492a);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    public static void m25458b(Context context, String str, DialogInterface.OnClickListener onClickListener) {
        AlertDialog alertDialog = f48492a;
        if (alertDialog != null) {
            try {
                alertDialog.hide();
                f48492a = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        SpannableString spannableString = new SpannableString("移出群聊");
        C13472a.m26100a().m26086a(spannableString, "移出群聊", "移出群聊", Color.parseColor("#333333"));
        SpannableString spannableString2 = new SpannableString("确定要将该用户移出群聊吗？");
        C13472a.m26100a().m26086a(spannableString2, "确定要将该用户移出群聊吗？", "确定要将该用户移出群聊吗？", Color.parseColor("#727272"));
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(spannableString);
        builder.setMessage(spannableString2);
        builder.setNegativeButton(m25457b("取消"), (DialogInterface.OnClickListener) null);
        builder.setPositiveButton("确定", onClickListener);
        try {
            AlertDialog show = builder.show();
            f48492a = show;
            show.setCanceledOnTouchOutside(false);
            m25464a(context, f48492a);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: c */
    public static void m25456c(Context context, DialogInterface.OnClickListener onClickListener) {
        AlertDialog alertDialog = f48492a;
        if (alertDialog != null) {
            try {
                alertDialog.hide();
                f48492a = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        SpannableString spannableString = new SpannableString("您已不是对方好友");
        C13472a.m26100a().m26086a(spannableString, "您已不是对方好友", "您已不是对方好友", Color.parseColor("#333333"));
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(spannableString);
        builder.setPositiveButton("确定", onClickListener);
        try {
            AlertDialog show = builder.show();
            f48492a = show;
            show.setCanceledOnTouchOutside(false);
            m25464a(context, f48492a);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: d */
    public static void m25455d(Context context, DialogInterface.OnClickListener onClickListener) {
        AlertDialog alertDialog = f48492a;
        if (alertDialog != null) {
            try {
                alertDialog.hide();
                f48492a = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        SpannableString spannableString = new SpannableString("删除会话");
        C13472a.m26100a().m26086a(spannableString, "删除会话", "删除会话", Color.parseColor("#333333"));
        SpannableString spannableString2 = new SpannableString("将删除此会话及所有聊天记录");
        C13472a.m26100a().m26086a(spannableString2, "将删除此会话及所有聊天记录", "将删除此会话及所有聊天记录", Color.parseColor("#727272"));
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(spannableString);
        builder.setMessage(spannableString2);
        builder.setNegativeButton(m25457b("取消"), (DialogInterface.OnClickListener) null);
        builder.setPositiveButton("确定", onClickListener);
        try {
            AlertDialog show = builder.show();
            f48492a = show;
            show.setCanceledOnTouchOutside(false);
            m25464a(context, f48492a);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: e */
    public static void m25454e(Context context, DialogInterface.OnClickListener onClickListener) {
        AlertDialog alertDialog = f48492a;
        if (alertDialog != null) {
            try {
                alertDialog.hide();
                f48492a = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        SpannableString spannableString = new SpannableString("删除群聊");
        C13472a.m26100a().m26086a(spannableString, "删除群聊", "删除群聊", Color.parseColor("#333333"));
        SpannableString spannableString2 = new SpannableString("您确定要删除并退出吗？");
        C13472a.m26100a().m26086a(spannableString2, "您确定要删除并退出吗？", "您确定要删除并退出吗？", Color.parseColor("#727272"));
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(spannableString);
        builder.setMessage(spannableString2);
        builder.setNegativeButton(m25457b("取消"), (DialogInterface.OnClickListener) null);
        builder.setPositiveButton("确定", onClickListener);
        try {
            AlertDialog show = builder.show();
            f48492a = show;
            show.setCanceledOnTouchOutside(false);
            m25464a(context, f48492a);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
