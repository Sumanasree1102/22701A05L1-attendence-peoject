
import mongoose from "mongoose";

const userSchema = new mongoose.Schema({
  name: String,
  email: { type: String, unique: true },
  password: String,
  employeeId: String,
  department: String,
  role: { type: String, enum: ["employee", "manager"], default: "employee" }
}, { timestamps: true });

export default mongoose.model("User", userSchema);
