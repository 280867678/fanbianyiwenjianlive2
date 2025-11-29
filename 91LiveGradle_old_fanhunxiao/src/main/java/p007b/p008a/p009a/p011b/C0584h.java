package p007b.p008a.p009a.p011b;

import android.content.Context;
import android.util.Log;
import com.j256.ormlite.dao.AbstractC2116Dao;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.j256.ormlite.stmt.DeleteBuilder;
import com.j256.ormlite.stmt.Where;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/* renamed from: b.a.a.b.h */
public class C0584h<T> {

    /* renamed from: a */
    public final AbstractC2116Dao<T, Integer> f143a;

    /* renamed from: b */
    public final C0580d f144b;

    public C0584h(Context context, Class<T> cls) {
        this.f144b = C0580d.m36a(context.getApplicationContext());
        this.f143a = this.f144b.getDao(cls);
    }

    /* renamed from: a */
    public List<T> mo11230a() {
        try {
            return this.f143a.queryForAll();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public boolean mo11231a(T t) {
        int i;
        try {
            i = this.f143a.create(t);
        } catch (SQLException e) {
            e.printStackTrace();
            i = 0;
        }
        return i > 0;
    }

    /* renamed from: a */
    public boolean mo11232a(Map<String, Object> map) {
        DeleteBuilder<T, Integer> deleteBuilder = this.f143a.deleteBuilder();
        Where<T, Integer> where = deleteBuilder.where();
        try {
            where.isNotNull(DatabaseFieldConfigLoader.FIELD_NAME_ID);
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                where.and().mo34321eq(entry.getKey(), entry.getValue());
            }
            return deleteBuilder.delete() > 0;
        } catch (SQLException e) {
            Log.e("OrmLiteDao", "delete error,delete line:" + 0, e);
            return false;
        }
    }
}
