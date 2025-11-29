package com.alibaba.android.alpha;

import android.text.TextUtils;
import android.util.Xml;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
class ConfigParser {
    private static final String ATTRIBUTE_EXECUTE_PRIORITY = "executePriority";
    private static final String ATTRIBUTE_PROCESS_NAME = "process";
    private static final String ATTRIBUTE_PROJECT_MODE = "mode";
    private static final String ATTRIBUTE_TASK_CLASS = "class";
    private static final String ATTRIBUTE_TASK_NAME = "name";
    private static final String ATTRIBUTE_TASK_PREDECESSOR = "predecessor";
    private static final String ATTRIBUTE_THREAD_PRIORITY = "threadPriority";
    private static final String MODE_ALL_PROCESS = "allProcess";
    private static final String MODE_MAIN_PROCESS = "mainProcess";
    private static final String MODE_SECONDARY_PROCESS = "secondaryProcess";
    private static final String PREDECESSOR_DIVIDER = ",";
    private static final String TAG_PROJECT = "project";
    private static final String TAG_PROJECTS = "projects";
    private static final String TAG_TASK = "task";

    public List<ProjectInfo> parse(InputStream inputStream) {
        try {
            XmlPullParser newPullParser = Xml.newPullParser();
            newPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
            newPullParser.setInput(inputStream, null);
            newPullParser.nextTag();
            List<TaskBundle> readProjects = readProjects(newPullParser);
            ArrayList arrayList = new ArrayList();
            for (TaskBundle taskBundle : readProjects) {
                arrayList.add(createProject(taskBundle));
            }
            return arrayList;
        } catch (FileNotFoundException e) {
            AlphaLog.w(e);
            return null;
        } catch (IOException e2) {
            AlphaLog.w(e2);
            return null;
        } catch (XmlPullParserException e3) {
            AlphaLog.w(e3);
            return null;
        }
    }

    private List<TaskBundle> readProjects(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        xmlPullParser.require(2, null, TAG_PROJECTS);
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (TAG_PROJECT.equals(xmlPullParser.getName())) {
                    arrayList.add(readProject(xmlPullParser));
                } else {
                    skip(xmlPullParser);
                }
            }
        }
        return arrayList;
    }

    private TaskBundle readProject(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        xmlPullParser.require(2, null, TAG_PROJECT);
        ArrayList arrayList = new ArrayList();
        int readMode = readMode(xmlPullParser);
        String attributeValue = xmlPullParser.getAttributeValue(null, "process");
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (TAG_TASK.equals(xmlPullParser.getName())) {
                    arrayList.add(readTask(xmlPullParser));
                } else {
                    skip(xmlPullParser);
                }
            }
        }
        return new TaskBundle(readMode, attributeValue, arrayList);
    }

    private TaskInfo readTask(XmlPullParser xmlPullParser) throws IOException, XmlPullParserException {
        xmlPullParser.require(2, null, TAG_TASK);
        String attributeValue = xmlPullParser.getAttributeValue(null, "name");
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "class");
        String attributeValue3 = xmlPullParser.getAttributeValue(null, ATTRIBUTE_TASK_PREDECESSOR);
        String attributeValue4 = xmlPullParser.getAttributeValue(null, ATTRIBUTE_THREAD_PRIORITY);
        String attributeValue5 = xmlPullParser.getAttributeValue(null, ATTRIBUTE_EXECUTE_PRIORITY);
        if (TextUtils.isEmpty(attributeValue)) {
            throw new RuntimeException("Task name is not set.");
        } else if (!TextUtils.isEmpty(attributeValue2)) {
            TaskInfo taskInfo = new TaskInfo(attributeValue, attributeValue2);
            if (!TextUtils.isEmpty(attributeValue3)) {
                taskInfo.addPredecessors(parsePredecessorId(attributeValue3));
            }
            if (!TextUtils.isEmpty(attributeValue4)) {
                taskInfo.threadPriority = Integer.parseInt(attributeValue4);
            }
            if (!TextUtils.isEmpty(attributeValue5)) {
                taskInfo.executePriority = Integer.parseInt(attributeValue5);
            }
            xmlPullParser.nextTag();
            xmlPullParser.require(3, null, TAG_TASK);
            return taskInfo;
        } else {
            throw new RuntimeException("The path of task : " + attributeValue + " is not set.");
        }
    }

    private List<String> parsePredecessorId(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return Arrays.asList(TextUtils.split(str.replace(ConstantUtils.PLACEHOLDER_STR_ONE, ""), PREDECESSOR_DIVIDER));
    }

    private int readMode(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, ATTRIBUTE_PROJECT_MODE);
        if (MODE_ALL_PROCESS.equals(attributeValue)) {
            return 3;
        }
        if (MODE_MAIN_PROCESS.equals(attributeValue)) {
            return 1;
        }
        return MODE_SECONDARY_PROCESS.equals(attributeValue) ? 2 : 3;
    }

    private void skip(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.getEventType() == 2) {
            int i = 1;
            while (i != 0) {
                int next = xmlPullParser.next();
                if (next == 2) {
                    i++;
                } else if (next == 3) {
                    i--;
                }
            }
            return;
        }
        throw new IllegalStateException();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005b A[LOOP:0: B:3:0x000b->B:26:0x005b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0061 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.alibaba.android.alpha.ConfigParser.ProjectInfo createProject(com.alibaba.android.alpha.ConfigParser.TaskBundle r8) {
        /*
            r7 = this;
            java.util.List<com.alibaba.android.alpha.ConfigParser$TaskInfo> r0 = r8.taskList
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.util.Iterator r2 = r0.iterator()
        L_0x000b:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x007a
            java.lang.Object r3 = r2.next()
            com.alibaba.android.alpha.ConfigParser$TaskInfo r3 = (com.alibaba.android.alpha.ConfigParser.TaskInfo) r3
            r4 = 0
            java.lang.String r5 = r3.path     // Catch: IllegalAccessException -> 0x0042, InstantiationException -> 0x004a, ClassNotFoundException -> 0x0052
            java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch: IllegalAccessException -> 0x0042, InstantiationException -> 0x004a, ClassNotFoundException -> 0x0052
            java.lang.Object r5 = r5.newInstance()     // Catch: IllegalAccessException -> 0x0042, InstantiationException -> 0x004a, ClassNotFoundException -> 0x0052
            com.alibaba.android.alpha.Task r5 = (com.alibaba.android.alpha.Task) r5     // Catch: IllegalAccessException -> 0x0042, InstantiationException -> 0x004a, ClassNotFoundException -> 0x0052
            java.lang.String r4 = r3.id     // Catch: IllegalAccessException -> 0x003c, InstantiationException -> 0x003e, ClassNotFoundException -> 0x0040
            r5.setName(r4)     // Catch: IllegalAccessException -> 0x003c, InstantiationException -> 0x003e, ClassNotFoundException -> 0x0040
            int r4 = r3.threadPriority     // Catch: IllegalAccessException -> 0x003c, InstantiationException -> 0x003e, ClassNotFoundException -> 0x0040
            if (r4 == 0) goto L_0x0032
            int r4 = r3.threadPriority     // Catch: IllegalAccessException -> 0x003c, InstantiationException -> 0x003e, ClassNotFoundException -> 0x0040
            r5.setThreadPriority(r4)     // Catch: IllegalAccessException -> 0x003c, InstantiationException -> 0x003e, ClassNotFoundException -> 0x0040
        L_0x0032:
            int r4 = r3.executePriority     // Catch: IllegalAccessException -> 0x003c, InstantiationException -> 0x003e, ClassNotFoundException -> 0x0040
            if (r4 == 0) goto L_0x0059
            int r4 = r3.executePriority     // Catch: IllegalAccessException -> 0x003c, InstantiationException -> 0x003e, ClassNotFoundException -> 0x0040
            r5.setExecutePriority(r4)     // Catch: IllegalAccessException -> 0x003c, InstantiationException -> 0x003e, ClassNotFoundException -> 0x0040
            goto L_0x0059
        L_0x003c:
            r4 = move-exception
            goto L_0x0046
        L_0x003e:
            r4 = move-exception
            goto L_0x004e
        L_0x0040:
            r4 = move-exception
            goto L_0x0056
        L_0x0042:
            r5 = move-exception
            r6 = r5
            r5 = r4
            r4 = r6
        L_0x0046:
            com.alibaba.android.alpha.AlphaLog.w(r4)
            goto L_0x0059
        L_0x004a:
            r5 = move-exception
            r6 = r5
            r5 = r4
            r4 = r6
        L_0x004e:
            com.alibaba.android.alpha.AlphaLog.w(r4)
            goto L_0x0059
        L_0x0052:
            r5 = move-exception
            r6 = r5
            r5 = r4
            r4 = r6
        L_0x0056:
            com.alibaba.android.alpha.AlphaLog.w(r4)
        L_0x0059:
            if (r5 == 0) goto L_0x0061
            java.lang.String r3 = r3.id
            r1.put(r3, r5)
            goto L_0x000b
        L_0x0061:
            java.lang.RuntimeException r8 = new java.lang.RuntimeException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Can not reflect Task: "
            r0.append(r1)
            java.lang.String r1 = r3.path
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        L_0x007a:
            com.alibaba.android.alpha.Project$Builder r2 = new com.alibaba.android.alpha.Project$Builder
            r2.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x0083:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x00d5
            java.lang.Object r3 = r0.next()
            com.alibaba.android.alpha.ConfigParser$TaskInfo r3 = (com.alibaba.android.alpha.ConfigParser.TaskInfo) r3
            java.lang.String r4 = r3.id
            java.lang.Object r4 = r1.get(r4)
            com.alibaba.android.alpha.Task r4 = (com.alibaba.android.alpha.Task) r4
            r2.add(r4)
            java.util.List<java.lang.String> r3 = r3.predecessorList
            boolean r4 = r3.isEmpty()
            if (r4 != 0) goto L_0x0083
            java.util.Iterator r3 = r3.iterator()
        L_0x00a6:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0083
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r1.get(r4)
            com.alibaba.android.alpha.Task r5 = (com.alibaba.android.alpha.Task) r5
            if (r5 == 0) goto L_0x00be
            r2.after(r5)
            goto L_0x00a6
        L_0x00be:
            java.lang.RuntimeException r8 = new java.lang.RuntimeException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "No such task: "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        L_0x00d5:
            com.alibaba.android.alpha.ConfigParser$ProjectInfo r0 = new com.alibaba.android.alpha.ConfigParser$ProjectInfo
            com.alibaba.android.alpha.Project r1 = r2.create()
            int r2 = r8.mode
            java.lang.String r8 = r8.processName
            r0.<init>(r1, r2, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.alpha.ConfigParser.createProject(com.alibaba.android.alpha.ConfigParser$TaskBundle):com.alibaba.android.alpha.ConfigParser$ProjectInfo");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class TaskBundle {
        public int mode;
        public String processName;
        public List<TaskInfo> taskList;

        public TaskBundle(int i, String str, List<TaskInfo> list) {
            this.taskList = new ArrayList();
            this.mode = 3;
            this.processName = "";
            this.mode = i;
            this.processName = str;
            this.taskList = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class TaskInfo {
        public String id;
        public String path;
        public List<String> predecessorList = new ArrayList();
        public int threadPriority = 0;
        public int executePriority = 0;

        public TaskInfo(String str, String str2) {
            this.id = str;
            this.path = str2;
        }

        public void addPredecessors(List<String> list) {
            this.predecessorList.addAll(list);
        }

        public boolean isFirst() {
            return this.predecessorList.isEmpty();
        }

        public String toString() {
            return "TaskInfo id: " + this.id;
        }
    }

    /* loaded from: classes.dex */
    public static class ProjectInfo {
        public int mode;
        public String processName;
        public Task project;

        public ProjectInfo(Task task, int i, String str) {
            this.mode = 3;
            this.project = task;
            this.mode = i;
            this.processName = str;
        }
    }
}
