package com.one.cucumber.utils;

import co.tinode.tinodesdk.p041db.TopicDb;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.one.cucumber.C8614a;
import com.one.cucumber.entity.HistoryBean;
import com.one.cucumber.entity.download.PayMovieLengthInfo;
import com.one.cucumber.p292ui.mine.C9988c;
import com.one.cucumber.p292ui.mine.DownloadState;
import java.util.List;
import org.xutils.C21620x;
import org.xutils.DbManager;
import org.xutils.p603ex.DbException;

/* renamed from: com.one.cucumber.utils.p */
/* loaded from: classes4.dex */
public class C10712p {

    /* renamed from: a */
    private static List<C9988c> f36378a;

    /* renamed from: b */
    private static List<C9988c> f36379b;

    /* renamed from: a */
    public static boolean m36126a(int i) {
        try {
            f36378a = C21620x.getDb(C8614a.f27783c).selector(C9988c.class).where("downloadId", "=", Integer.valueOf(i)).findAll();
        } catch (DbException e) {
            e.printStackTrace();
        }
        List<C9988c> list = f36378a;
        return list != null && list.size() > 0;
    }

    /* renamed from: b */
    public static int m36120b(int i) {
        if (!m36126a(i)) {
            return 0;
        }
        try {
            f36378a = C21620x.getDb(C8614a.f27783c).selector(C9988c.class).where("downloadId", "=", Integer.valueOf(i)).where(TransferTable.f7661e, "=", DownloadState.FINISHED).findAll();
        } catch (DbException e) {
            e.printStackTrace();
        }
        List<C9988c> list = f36378a;
        return (list == null || list.size() == 0) ? 1 : 2;
    }

    /* renamed from: a */
    public static int m36127a() {
        try {
            f36379b = C21620x.getDb(C8614a.f27783c).selector(C9988c.class).where(TransferTable.f7661e, "!=", DownloadState.FINISHED).findAll();
        } catch (DbException e) {
            e.printStackTrace();
        }
        List<C9988c> list = f36379b;
        if (list == null || list.size() == 0) {
            return 0;
        }
        return f36379b.size();
    }

    /* renamed from: a */
    public static HistoryBean m36124a(long j, HistoryBean historyBean) {
        try {
            PayMovieLengthInfo payMovieLengthInfo = (PayMovieLengthInfo) C21620x.getDb(C8614a.f27783c).selector(PayMovieLengthInfo.class).where(TopicDb.COLUMN_NAME_USERID, "=", Long.valueOf(j)).and("movieId", "=", Integer.valueOf(historyBean.getMovId())).and("isLocal", "=", false).findFirst();
            if (payMovieLengthInfo != null) {
                historyBean.setPercent(payMovieLengthInfo.getPercent());
                return historyBean;
            }
        } catch (DbException e) {
            e.printStackTrace();
        }
        return historyBean;
    }

    /* renamed from: a */
    public static C9988c m36123a(long j, C9988c cVar) {
        try {
            PayMovieLengthInfo payMovieLengthInfo = (PayMovieLengthInfo) C21620x.getDb(C8614a.f27783c).selector(PayMovieLengthInfo.class).where(TopicDb.COLUMN_NAME_USERID, "=", Long.valueOf(j)).and("movieId", "=", Integer.valueOf(cVar.getDownId())).and("isLocal", "=", true).findFirst();
            if (payMovieLengthInfo != null) {
                cVar.setPercent(payMovieLengthInfo.getPercent());
                return cVar;
            }
        } catch (DbException e) {
            e.printStackTrace();
        }
        return cVar;
    }

    /* renamed from: a */
    public static String m36125a(int i, int i2) {
        try {
            PayMovieLengthInfo payMovieLengthInfo = (PayMovieLengthInfo) C21620x.getDb(C8614a.f27783c).selector(PayMovieLengthInfo.class).where(TopicDb.COLUMN_NAME_USERID, "=", Integer.valueOf(i)).and("movieId", "=", Integer.valueOf(i2)).and("isLocal", "=", true).findFirst();
            return payMovieLengthInfo != null ? payMovieLengthInfo.getPercent() : "";
        } catch (DbException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public static void m36122a(PayMovieLengthInfo payMovieLengthInfo) {
        DbManager db = C21620x.getDb(C8614a.f27783c);
        try {
            List findAll = db.selector(PayMovieLengthInfo.class).where(TopicDb.COLUMN_NAME_USERID, "=", Long.valueOf(payMovieLengthInfo.getUserId())).and("movieId", "=", Long.valueOf(payMovieLengthInfo.getMovieId())).and("isLocal", "=", Boolean.valueOf(payMovieLengthInfo.isLocal())).findAll();
            if (findAll == null || findAll.size() == 0) {
                db.saveBindingId(payMovieLengthInfo);
            } else {
                payMovieLengthInfo.setId(((PayMovieLengthInfo) findAll.get(0)).getId());
                db.update(payMovieLengthInfo, new String[0]);
            }
        } catch (DbException e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static String m36121a(String str, long j) {
        try {
            C9988c cVar = (C9988c) C21620x.getDb(C8614a.f27783c).selector(C9988c.class).where("url", "=", str).and("downloadId", "=", Long.valueOf(j)).findFirst();
            if (cVar == null) {
                return "";
            }
            C10624ag.m36652e("list ===" + cVar.toString());
            return cVar.getFileName();
        } catch (DbException e) {
            e.printStackTrace();
            return "";
        }
    }
}
