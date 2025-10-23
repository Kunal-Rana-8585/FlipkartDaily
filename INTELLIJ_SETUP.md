# IntelliJ IDEA Setup Guide

## Issue: "JDK isn't specified for module 'flipkart-daily'"

This issue has been **automatically resolved** by creating the necessary IntelliJ IDEA configuration files.

## ✅ What Was Done

Created the following configuration files:
- `.idea/misc.xml` - Project JDK configuration (Java 17)
- `.idea/compiler.xml` - Compiler settings
- `.idea/modules.xml` - Module configuration
- `flipkart-daily.iml` - Module definition

## 🔄 Next Steps in IntelliJ IDEA

### Option 1: Reload Project (Recommended)

1. In IntelliJ IDEA, go to **File → Invalidate Caches / Restart**
2. Select **Invalidate and Restart**
3. Wait for the project to re-index

### Option 2: Re-import Maven Project

1. Open the **Maven** tool window (right sidebar or View → Tool Windows → Maven)
2. Click the **Reload All Maven Projects** button (circular arrows icon)
3. Wait for Maven to sync

### Option 3: Manually Configure JDK (If Still Having Issues)

If the above doesn't work, manually set the JDK:

1. **File → Project Structure** (⌘; on Mac, Ctrl+Alt+Shift+S on Windows/Linux)
2. Under **Project Settings → Project**:
   - **SDK**: Select **17** (or click **Add SDK** if not listed)
   - **Language Level**: Select **17 - Sealed types, always-strict floating-point semantics**
3. Under **Project Settings → Modules**:
   - Select **flipkart-daily** module
   - Go to **Sources** tab
   - Ensure **Language level** is **17**
4. Click **OK**

## ✅ Verify Configuration

After reloading, verify the setup:

1. **Check Maven Configuration**:
   - Maven tool window should show "flipkart-daily" project
   - No red errors

2. **Check Build**:
   ```bash
   ./mvnw clean compile
   ```
   Should complete successfully ✓

3. **Run Application**:
   - Right-click `FlipkartDailyApplication.java`
   - Select **Run 'FlipkartDailyApplication'**
   - Should start on http://localhost:8080

## 🔍 Troubleshooting

### If "17" JDK is not available:

1. **Download JDK 17**:
   - IntelliJ: File → Project Structure → SDKs → + → Download JDK
   - Select version **17** (OpenJDK or Oracle)
   - Click **Download**

2. **Or use existing Java 17** (already installed on your system):
   - File → Project Structure → SDKs → + → Add JDK
   - Navigate to: `/usr/local/Cellar/openjdk@17/` (macOS with Homebrew)
   - Or find your Java installation:
     ```bash
     /usr/libexec/java_home -V  # macOS
     ```

### If Maven dependencies are not resolving:

1. Right-click on **pom.xml**
2. Select **Maven → Reimport**
3. Or: **Maven tool window → Reload All Maven Projects**

### If still getting errors:

1. **Close IntelliJ IDEA completely**
2. **Delete** `.idea` folder and `*.iml` files:
   ```bash
   rm -rf .idea *.iml
   ```
3. **Re-open the project**:
   - File → Open
   - Select the project folder
   - IntelliJ will auto-detect it as a Maven project
4. **When prompted**, select:
   - "Trust Project"
   - "Import as Maven Project"

## 📋 Current Configuration

- **Project Name**: flipkart-daily
- **Java Version**: 17
- **Build Tool**: Maven
- **Spring Boot**: 3.1.5
- **Module Name**: flipkart-daily

## 🎯 Expected Behavior

After proper configuration, you should be able to:

- ✅ See green checkmarks in Project view (no errors)
- ✅ Auto-complete working for all classes
- ✅ Run/Debug configurations available
- ✅ Maven lifecycle commands working
- ✅ Tests running successfully

## 🚀 Quick Test

Test that everything works:

```bash
# In terminal
./mvnw clean test

# Or in IntelliJ
# Right-click on test folder → Run 'All Tests'
```

Both should show all tests passing ✓

---

**Note**: The essential IntelliJ configuration files are now tracked in Git to prevent this issue for other developers. However, personal preferences and caches in `.idea/` are still ignored.

