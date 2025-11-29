package com.facebook.stetho.dumpapp.plugins;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.text.TextUtils;
import com.facebook.stetho.dumpapp.DumpUsageException;
import com.facebook.stetho.dumpapp.DumperContext;
import com.facebook.stetho.dumpapp.DumperPlugin;
import com.facebook.stetho.inspector.domstorage.SharedPreferencesHelper;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.File;
import java.io.PrintStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;
import javax.annotation.Nonnull;

public class SharedPreferencesDumperPlugin implements DumperPlugin {
    private static final String NAME = "prefs";
    private static final String XML_SUFFIX = ".xml";
    private final Context mAppContext;

    public String getName() {
        return NAME;
    }

    public SharedPreferencesDumperPlugin(Context context) {
        this.mAppContext = context.getApplicationContext();
    }

    public void dump(DumperContext dumperContext) throws DumpUsageException {
        PrintStream stdout = dumperContext.getStdout();
        dumperContext = dumperContext.getArgsAsList();
        String str = dumperContext.isEmpty() ? "" : (String) dumperContext.remove(0);
        if (str.equals("print")) {
            doPrint(stdout, dumperContext);
        } else if (str.equals("write")) {
            doWrite(dumperContext);
        } else {
            doUsage(stdout);
        }
    }

    @SuppressLint({"CommitPrefEdits"})
    private void doWrite(List<String> list) throws DumpUsageException {
        list = list.iterator();
        String nextArg = nextArg(list, "Expected <path>");
        String nextArg2 = nextArg(list, "Expected <key>");
        Enum of = SharedPreferencesDumperPlugin$Type.of(nextArg(list, "Expected <type>"));
        if (of != null) {
            Editor edit = getSharedPreferences(nextArg).edit();
            switch (SharedPreferencesDumperPlugin$1.$SwitchMap$com$facebook$stetho$dumpapp$plugins$SharedPreferencesDumperPlugin$Type[of.ordinal()]) {
                case 1:
                    edit.putBoolean(nextArg2, Boolean.valueOf(nextArgValue(list)).booleanValue());
                    break;
                case 2:
                    edit.putInt(nextArg2, Integer.valueOf(nextArgValue(list)).intValue());
                    break;
                case 3:
                    edit.putLong(nextArg2, Long.valueOf(nextArgValue(list)).longValue());
                    break;
                case 4:
                    edit.putFloat(nextArg2, Float.valueOf(nextArgValue(list)).floatValue());
                    break;
                case 5:
                    edit.putString(nextArg2, nextArgValue(list));
                    break;
                case 6:
                    putStringSet(edit, nextArg2, list);
                    break;
                default:
                    break;
            }
            edit.commit();
            return;
        }
        throw new DumpUsageException("Usage: prefs write <path> <key> <type> <value>, where type is one of: " + ", ");
    }

    @Nonnull
    private static String nextArg(Iterator<String> it, String str) throws DumpUsageException {
        if (it.hasNext()) {
            return (String) it.next();
        }
        throw new DumpUsageException(str);
    }

    @Nonnull
    private static String nextArgValue(Iterator<String> it) throws DumpUsageException {
        return nextArg(it, "Expected <value>");
    }

    @TargetApi(11)
    private static void putStringSet(Editor editor, String str, Iterator<String> it) {
        Set hashSet = new HashSet();
        while (it.hasNext()) {
            hashSet.add(it.next());
        }
        editor.putStringSet(str, hashSet);
    }

    private void doPrint(PrintStream printStream, List<String> list) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mAppContext.getApplicationInfo().dataDir);
        stringBuilder.append("/shared_prefs");
        String str = "";
        printRecursive(printStream, stringBuilder.toString(), "", list.isEmpty() ? str : (String) list.get(0), list.size() > 1 ? (String) list.get(1) : str);
    }

    private void printRecursive(PrintStream printStream, String str, String str2, String str3, String str4) {
        File file = new File(str, str2);
        int i = 0;
        if (file.isFile()) {
            if (str2.endsWith(XML_SUFFIX) != null) {
                printFile(printStream, str2.substring(0, str2.length() - 4), str4);
            }
        } else if (file.isDirectory()) {
            String[] list = file.list();
            if (list != null) {
                while (i < list.length) {
                    String str5;
                    if (TextUtils.isEmpty(str2)) {
                        str5 = list[i];
                    } else {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(str2);
                        stringBuilder.append(File.separator);
                        stringBuilder.append(list[i]);
                        str5 = stringBuilder.toString();
                    }
                    String str6 = str5;
                    if (str6.startsWith(str3)) {
                        printRecursive(printStream, str, str6, str3, str4);
                    }
                    i++;
                }
            }
        }
    }

    private void printFile(PrintStream printStream, String str, String str2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(":");
        printStream.println(stringBuilder.toString());
        for (Entry entry : SharedPreferencesHelper.getSharedPreferenceEntriesSorted(getSharedPreferences(str))) {
            if (((String) entry.getKey()).startsWith(str2)) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(ConstantUtils.PLACEHOLDER_STR_TWO);
                stringBuilder2.append((String) entry.getKey());
                stringBuilder2.append(" = ");
                stringBuilder2.append(entry.getValue());
                printStream.println(stringBuilder2.toString());
            }
        }
    }

    private void doUsage(PrintStream printStream) {
        StringBuilder stringBuilder = new StringBuilder();
        String str = "Usage: dumpapp prefs ";
        stringBuilder.append(str);
        stringBuilder.append("<command> [command-options]");
        printStream.println(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append("print [pathPrefix [keyPrefix]]");
        printStream.println(stringBuilder.toString());
        stringBuilder = new StringBuilder("       dumpapp prefs ");
        stringBuilder.append("write <path> <key> <");
        stringBuilder = SharedPreferencesDumperPlugin$Type.appendNamesList(stringBuilder, "|");
        stringBuilder.append("> <value>");
        printStream.println(stringBuilder);
        printStream.println();
        printStream.println("dumpapp prefs print: Print all matching values from the shared preferences");
        printStream.println();
        printStream.println("dumpapp prefs write: Writes a value to the shared preferences");
    }

    private SharedPreferences getSharedPreferences(String str) {
        return this.mAppContext.getSharedPreferences(str, 4);
    }
}
