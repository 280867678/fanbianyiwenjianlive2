package io.requery.android.database.sqlite;

class SQLiteStatementType {
    public static final int STATEMENT_ABORT = 6;
    public static final int STATEMENT_ATTACH = 3;
    public static final int STATEMENT_BEGIN = 4;
    public static final int STATEMENT_COMMIT = 5;
    public static final int STATEMENT_DDL = 8;
    public static final int STATEMENT_OTHER = 99;
    public static final int STATEMENT_PRAGMA = 7;
    public static final int STATEMENT_SELECT = 1;
    public static final int STATEMENT_UNPREPARED = 9;
    public static final int STATEMENT_UPDATE = 2;

    private SQLiteStatementType() {
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int getSqlStatementType(java.lang.String r13) {
        /*
        r13 = r13.trim();
        r0 = r13.length();
        r1 = 99;
        r2 = 3;
        if (r0 >= r2) goto L_0x000e;
    L_0x000d:
        return r1;
    L_0x000e:
        r0 = 0;
        r13 = r13.substring(r0, r2);
        r3 = java.util.Locale.US;
        r13 = r13.toUpperCase(r3);
        r3 = -1;
        r4 = r13.hashCode();
        r5 = 9;
        r6 = 8;
        r7 = 7;
        r8 = 4;
        r9 = 6;
        r10 = 2;
        r11 = 1;
        r12 = 5;
        switch(r4) {
            case 64905: goto L_0x00d0;
            case 64948: goto L_0x00c5;
            case 65153: goto L_0x00bb;
            case 65636: goto L_0x00b0;
            case 66913: goto L_0x00a6;
            case 66998: goto L_0x009b;
            case 67563: goto L_0x0091;
            case 67571: goto L_0x0086;
            case 67969: goto L_0x007b;
            case 68795: goto L_0x0071;
            case 72654: goto L_0x0066;
            case 79487: goto L_0x005a;
            case 81021: goto L_0x004f;
            case 81327: goto L_0x0043;
            case 81978: goto L_0x0038;
            case 84233: goto L_0x002d;
            default: goto L_0x002b;
        };
    L_0x002b:
        goto L_0x00db;
    L_0x002d:
        r0 = "UPD";
        r13 = r13.equals(r0);
        if (r13 == 0) goto L_0x00db;
    L_0x0035:
        r13 = 2;
        goto L_0x00dc;
    L_0x0038:
        r4 = "SEL";
        r13 = r13.equals(r4);
        if (r13 == 0) goto L_0x00db;
    L_0x0040:
        r13 = 0;
        goto L_0x00dc;
    L_0x0043:
        r0 = "ROL";
        r13 = r13.equals(r0);
        if (r13 == 0) goto L_0x00db;
    L_0x004b:
        r13 = 8;
        goto L_0x00dc;
    L_0x004f:
        r0 = "REP";
        r13 = r13.equals(r0);
        if (r13 == 0) goto L_0x00db;
    L_0x0057:
        r13 = 3;
        goto L_0x00dc;
    L_0x005a:
        r0 = "PRA";
        r13 = r13.equals(r0);
        if (r13 == 0) goto L_0x00db;
    L_0x0062:
        r13 = 10;
        goto L_0x00dc;
    L_0x0066:
        r0 = "INS";
        r13 = r13.equals(r0);
        if (r13 == 0) goto L_0x00db;
    L_0x006e:
        r13 = 1;
        goto L_0x00dc;
    L_0x0071:
        r0 = "END";
        r13 = r13.equals(r0);
        if (r13 == 0) goto L_0x00db;
    L_0x0079:
        r13 = 7;
        goto L_0x00dc;
    L_0x007b:
        r0 = "DRO";
        r13 = r13.equals(r0);
        if (r13 == 0) goto L_0x00db;
    L_0x0083:
        r13 = 12;
        goto L_0x00dc;
    L_0x0086:
        r0 = "DET";
        r13 = r13.equals(r0);
        if (r13 == 0) goto L_0x00db;
    L_0x008e:
        r13 = 15;
        goto L_0x00dc;
    L_0x0091:
        r0 = "DEL";
        r13 = r13.equals(r0);
        if (r13 == 0) goto L_0x00db;
    L_0x0099:
        r13 = 4;
        goto L_0x00dc;
    L_0x009b:
        r0 = "CRE";
        r13 = r13.equals(r0);
        if (r13 == 0) goto L_0x00db;
    L_0x00a3:
        r13 = 11;
        goto L_0x00dc;
    L_0x00a6:
        r0 = "COM";
        r13 = r13.equals(r0);
        if (r13 == 0) goto L_0x00db;
    L_0x00ae:
        r13 = 6;
        goto L_0x00dc;
    L_0x00b0:
        r0 = "BEG";
        r13 = r13.equals(r0);
        if (r13 == 0) goto L_0x00db;
    L_0x00b8:
        r13 = 9;
        goto L_0x00dc;
    L_0x00bb:
        r0 = "ATT";
        r13 = r13.equals(r0);
        if (r13 == 0) goto L_0x00db;
    L_0x00c3:
        r13 = 5;
        goto L_0x00dc;
    L_0x00c5:
        r0 = "ANA";
        r13 = r13.equals(r0);
        if (r13 == 0) goto L_0x00db;
    L_0x00cd:
        r13 = 14;
        goto L_0x00dc;
    L_0x00d0:
        r0 = "ALT";
        r13 = r13.equals(r0);
        if (r13 == 0) goto L_0x00db;
    L_0x00d8:
        r13 = 13;
        goto L_0x00dc;
    L_0x00db:
        r13 = -1;
    L_0x00dc:
        switch(r13) {
            case 0: goto L_0x00e8;
            case 1: goto L_0x00e7;
            case 2: goto L_0x00e7;
            case 3: goto L_0x00e7;
            case 4: goto L_0x00e7;
            case 5: goto L_0x00e6;
            case 6: goto L_0x00e5;
            case 7: goto L_0x00e5;
            case 8: goto L_0x00e4;
            case 9: goto L_0x00e3;
            case 10: goto L_0x00e2;
            case 11: goto L_0x00e1;
            case 12: goto L_0x00e1;
            case 13: goto L_0x00e1;
            case 14: goto L_0x00e0;
            case 15: goto L_0x00e0;
            default: goto L_0x00df;
        };
    L_0x00df:
        return r1;
    L_0x00e0:
        return r5;
    L_0x00e1:
        return r6;
    L_0x00e2:
        return r7;
    L_0x00e3:
        return r8;
    L_0x00e4:
        return r9;
    L_0x00e5:
        return r12;
    L_0x00e6:
        return r2;
    L_0x00e7:
        return r10;
    L_0x00e8:
        return r11;
        */
        throw new UnsupportedOperationException("Method not decompiled: io.requery.android.database.sqlite.SQLiteStatementType.getSqlStatementType(java.lang.String):int");
    }
}
