# Complete GitHub Repository Setup Guide

## Part 1: Creating the Repository on GitHub

### Step-by-Step Instructions

#### 1. **Owner** (Already set to "lais1996")
   - ✅ **Best Practice:** Keep it as your personal account unless you're part of an organization
   - This determines who owns the repository

#### 2. **Repository name** ⭐ REQUIRED
   - **What to enter:** Choose a clear, descriptive name
   - **Examples:**
     - ✅ Good: `vehicle-booking-system`, `java-vehicle-booking`, `vehicle-booking-app`
     - ❌ Bad: `project`, `test`, `my-code`, `untitled`
   - **Best Practices:**
     - Use lowercase letters
     - Use hyphens (-) instead of spaces
     - Make it descriptive but concise (2-4 words)
     - Avoid special characters
   - **For this project:** I recommend: `vehicle-booking-system` or `java-vehicle-booking`

#### 3. **Description** (Optional but Recommended)
   - **What to enter:** A brief explanation of what your project does
   - **Example:** "A Java application for booking vehicles (land, air, water) with customer management"
   - **Best Practices:**
     - Keep it under 160 characters (for better display)
     - Be specific about what the project does
     - Mention the main technology (Java in this case)
   - **Character limit:** 350 characters

#### 4. **Visibility** ⭐ REQUIRED
   - **Options:**
     - **Public:** Anyone can see your code
     - **Private:** Only you (and people you invite) can see it
   - **Best Practices:**
     - **Public:** Use for portfolio projects, learning projects, open-source
     - **Private:** Use for school assignments, personal projects, work projects
   - **For this project:** Since it's a university project, choose **Private** (unless your professor wants it public)

#### 5. **Add README** (Toggle)
   - **Current setting:** Off
   - **Recommendation:** ⚠️ **KEEP IT OFF** (we already have files to push)
   - **Why?** If you check this, GitHub will create a README.md file, which can cause merge conflicts when you push your existing code
   - **Best Practice:** 
     - ✅ Check it if starting a brand new empty project
     - ❌ Don't check it if you already have code (like we do)

#### 6. **Add .gitignore** (Dropdown)
   - **Current setting:** "No .gitignore"
   - **Recommendation:** ⚠️ **KEEP IT AS "No .gitignore"** (we already created one)
   - **Why?** We already have a `.gitignore` file in our project
   - **Best Practice:**
     - If you don't have one, select "Java" from the dropdown
     - Since we already have one, leave it as "No .gitignore"

#### 7. **Add license** (Dropdown)
   - **Current setting:** "No license"
   - **Recommendation:** 
     - For **Private repositories:** Leave as "No license" (not needed)
     - For **Public repositories:** Choose "MIT License" (most common and permissive)
   - **Best Practices:**
     - **MIT License:** Most popular, very permissive, good for learning projects
     - **Apache 2.0:** More detailed, good for larger projects
     - **GPL:** Requires derivative works to also be open source
   - **For this project:** Since it's a university assignment, "No license" is fine

### Summary of Recommended Settings:
```
Owner: lais1996 (keep as is)
Repository name: vehicle-booking-system
Description: A Java application for booking vehicles (land, air, water) with customer management
Visibility: Private (recommended for university projects)
Add README: OFF ❌
Add .gitignore: No .gitignore ❌
Add license: No license (or MIT if public)
```

---

## Part 2: After Creating the Repository

Once you click "Create repository", GitHub will show you a page with instructions. Since we already have code, follow these steps:

### Step 1: Connect Your Local Repository to GitHub

GitHub will show you a URL like:
```
https://github.com/lais1996/vehicle-booking-system.git
```

### Step 2: Run These Commands in Your Terminal

```bash
# Add GitHub as remote repository
git remote add origin https://github.com/lais1996/YOUR_REPO_NAME.git

# Rename branch to 'main' (GitHub's default)
git branch -M main

# Push your code to GitHub
git push -u origin main
```

### Step 3: Authentication

When you push, GitHub will ask for credentials:
- **Username:** Your GitHub username (lais1996)
- **Password:** Use a **Personal Access Token** (NOT your GitHub password)

#### How to Create a Personal Access Token:
1. Go to: https://github.com/settings/tokens
2. Click "Generate new token" → "Generate new token (classic)"
3. Give it a name: "Vehicle Booking Project"
4. Select expiration: 90 days (or your preference)
5. Check the scope: **repo** (full control of private repositories)
6. Click "Generate token"
7. **COPY THE TOKEN IMMEDIATELY** (you won't see it again!)
8. Use this token as your password when pushing

---

## Part 3: Best Practices Summary

### Repository Naming
- ✅ Use lowercase with hyphens: `my-awesome-project`
- ✅ Be descriptive: `vehicle-booking-system`
- ❌ Avoid: spaces, special characters, generic names

### README Files
- Always add a README.md to explain your project
- Include: What it does, How to run it, Technologies used
- We'll create one after pushing if needed

### .gitignore
- Always have a .gitignore file
- Excludes compiled files, IDE files, OS files
- We already have one! ✅

### Commits
- Make meaningful commit messages
- Commit often (small, logical changes)
- Example: "Add Main class for vehicle booking system"

### Branching
- Use `main` or `master` for stable code
- Create branches for new features
- Example: `git checkout -b feature/new-ui`

### Visibility
- **Private:** Personal projects, assignments, work
- **Public:** Portfolio, open-source, learning projects

---

## Part 4: What to Do Right Now

1. **Fill out the GitHub form** with these settings:
   - Name: `vehicle-booking-system`
   - Description: `A Java application for booking vehicles (land, air, water) with customer management`
   - Visibility: **Private** (recommended)
   - README: **OFF**
   - .gitignore: **No .gitignore**
   - License: **No license**

2. **Click "Create repository"**

3. **Copy the repository URL** that GitHub shows you

4. **Come back here** and I'll help you push your code!

---

## Common Mistakes to Avoid

❌ **Don't initialize with README** if you already have code (causes conflicts)
❌ **Don't use your GitHub password** for pushing (use Personal Access Token)
❌ **Don't commit sensitive data** (passwords, API keys, personal info)
❌ **Don't commit compiled files** (.class files) - that's why we have .gitignore!
❌ **Don't use vague commit messages** like "update" or "fix"

✅ **Do use descriptive names** for repositories
✅ **Do write good commit messages** explaining what changed
✅ **Do keep .gitignore updated** as your project grows
✅ **Do make repositories private** for school/work projects
✅ **Do add a README** to help others understand your project

