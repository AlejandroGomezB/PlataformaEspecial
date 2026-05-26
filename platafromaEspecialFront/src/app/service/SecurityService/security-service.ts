import { Injectable } from '@angular/core';
import * as bcrypt from 'bcryptjs';

@Injectable({
  providedIn: 'root',
})
export class SecurityService {
   async encryptPassword(password: string): Promise<string> {

    const saltRounds = 10;

    return await bcrypt.hash(password, saltRounds);
  }

  async verifyPassword(
    password: string,
    hash: string
  ): Promise<boolean> {

    return await bcrypt.compare(password, hash);
  }
}
