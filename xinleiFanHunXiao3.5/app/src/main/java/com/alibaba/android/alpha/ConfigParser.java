package com.alibaba.android.alpha;

import android.text.TextUtils;
import android.util.Xml;
import com.alibaba.android.alpha.Project;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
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
            AlphaLog.m2506w(e);
            return null;
        } catch (IOException e2) {
            AlphaLog.m2506w(e2);
            return null;
        } catch (XmlPullParserException e3) {
            AlphaLog.m2506w(e3);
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
        String attributeValue = xmlPullParser.getAttributeValue(null, ATTRIBUTE_PROCESS_NAME);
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
        return Arrays.asList(TextUtils.split(str.replace(ConstantUtils.PLACEHOLDER_STR_ONE, ""), ","));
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
    */
    private ProjectInfo createProject(TaskBundle taskBundle) {
        Task task;
        ClassNotFoundException e;
        InstantiationException e2;
        IllegalAccessException e3;
        List<TaskInfo> list = taskBundle.taskList;
        HashMap hashMap = new HashMap();
        for (TaskInfo taskInfo : list) {
            try {
                task = (Task) Class.forName(taskInfo.path).newInstance();
                try {
                    task.setName(taskInfo.f88id);
                    if (taskInfo.threadPriority != 0) {
                        task.setThreadPriority(taskInfo.threadPriority);
                    }
                    if (taskInfo.executePriority != 0) {
                        task.setExecutePriority(taskInfo.executePriority);
                    }
                } catch (ClassNotFoundException e4) {
                    e = e4;
                    AlphaLog.m2506w(e);
                    if (task == null) {
                    }
                } catch (IllegalAccessException e5) {
                    e3 = e5;
                    AlphaLog.m2506w(e3);
                    if (task == null) {
                    }
                } catch (InstantiationException e6) {
                    e2 = e6;
                    AlphaLog.m2506w(e2);
                    if (task == null) {
                    }
                }
            } catch (ClassNotFoundException e7) {
                e = e7;
                task = null;
            } catch (IllegalAccessException e8) {
                e3 = e8;
                task = null;
            } catch (InstantiationException e9) {
                e2 = e9;
                task = null;
            }
            if (task == null) {
                hashMap.put(taskInfo.f88id, task);
            } else {
                throw new RuntimeException("Can not reflect Task: " + taskInfo.path);
            }
        }
        Project.Builder builder = new Project.Builder();
        for (TaskInfo taskInfo2 : list) {
            builder.add((Task) hashMap.get(taskInfo2.f88id));
            List<String> list2 = taskInfo2.predecessorList;
            if (!list2.isEmpty()) {
                for (String str : list2) {
                    Task task2 = (Task) hashMap.get(str);
                    if (task2 != null) {
                        builder.after(task2);
                    } else {
                        throw new RuntimeException("No such task: " + str);
                    }
                }
                continue;
            }
        }
        return new ProjectInfo(builder.create(), taskBundle.mode, taskBundle.processName);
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

        /* renamed from: id */
        public String f88id;
        public String path;
        public List<String> predecessorList = new ArrayList();
        public int threadPriority = 0;
        public int executePriority = 0;

        public TaskInfo(String str, String str2) {
            this.f88id = str;
            this.path = str2;
        }

        public void addPredecessors(List<String> list) {
            this.predecessorList.addAll(list);
        }

        public boolean isFirst() {
            return this.predecessorList.isEmpty();
        }

        public String toString() {
            return "TaskInfo id: " + this.f88id;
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
